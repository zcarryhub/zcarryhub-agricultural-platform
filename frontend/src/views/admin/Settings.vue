<template>
  <div>
    <h2>系统设置</h2>
    <el-card style="margin-top: 20px;">
      <el-form :model="form" label-width="120px">
        <el-form-item label="平台名称">
          <el-input v-model="form.platformName" placeholder="请输入平台名称" />
        </el-form-item>
        <el-form-item label="管理员密码">
          <el-input v-model="form.adminPassword" type="password" placeholder="请输入新密码（不修改则留空）" show-password />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSave" :loading="loading">保存设置</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { adminGetSettings, adminSaveSettings } from '../../api'

const loading = ref(false)
const form = ref({ platformName: '', adminPassword: '' })

onMounted(async () => {
  const res = await adminGetSettings()
  form.value.platformName = res.data.platformName
  form.value.adminPassword = ''
})

async function handleSave() {
  loading.value = true
  try {
    await adminSaveSettings(form.value)
    ElMessage.success('保存成功')
  } catch (e) { ElMessage.error(e.message) } finally { loading.value = false }
}
</script>