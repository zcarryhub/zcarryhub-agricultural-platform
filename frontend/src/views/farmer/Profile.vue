<template>
  <div>
    <h2>个人信息</h2>
    <el-card style="margin-top: 20px;">
      <el-form :model="form" label-width="100px">
        <el-form-item label="姓名">
          <el-input v-model="form.name" placeholder="请输入姓名" />
        </el-form-item>
        <el-form-item label="联系电话">
          <el-input v-model="form.phone" placeholder="请输入手机号" />
        </el-form-item>
        <el-form-item label="所在地区">
          <el-input v-model="form.region" placeholder="请输入所在地区" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSave" :loading="loading">保存信息</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { farmerGetProfile, farmerUpdateProfile } from '../../api'
import { userStore } from '../../stores/user'

const loading = ref(false)
const form = ref({ name: '', phone: '', region: '' })

onMounted(async () => {
  const res = await farmerGetProfile(userStore.user.id)
  form.value = { name: res.data.name, phone: res.data.phone, region: res.data.region }
})

async function handleSave() {
  loading.value = true
  try {
    await farmerUpdateProfile({ id: userStore.user.id, ...form.value })
    ElMessage.success('保存成功')
  } catch (e) {
    ElMessage.error(e.message)
  } finally {
    loading.value = false
  }
}
</script>