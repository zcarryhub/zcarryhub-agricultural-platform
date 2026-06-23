<template>
  <div>
    <h2>发布供应</h2>
    <el-card style="margin-top: 20px;">
      <el-form :model="form" label-width="120px">
        <el-form-item label="农产品品种">
          <el-select v-model="form.varietyId" placeholder="请选择品种" style="width: 100%;">
            <el-option v-for="v in varietyList" :key="v.id" :label="v.name" :value="v.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="供应数量">
          <el-input v-model="form.quantity" placeholder="请输入数量，单位：吨" />
        </el-form-item>
        <el-form-item label="单价">
          <el-input v-model="form.unitPrice" placeholder="请输入单价，单位：元/斤" />
        </el-form-item>
        <el-form-item label="产地">
          <el-input v-model="form.origin" placeholder="请输入产地，如：山东烟台" />
        </el-form-item>
        <el-form-item label="上市时间">
          <el-date-picker v-model="form.listingDate" type="date" placeholder="选择上市时间" value-format="YYYY-MM-DD" style="width: 100%;" />
        </el-form-item>
        <el-form-item label="产品描述">
          <el-input v-model="form.description" type="textarea" :rows="3" placeholder="请描述产品详情" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handlePublish" :loading="loading">提交发布</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { farmerPublishSupply, farmerVarietyList } from '../../api'
import { userStore } from '../../stores/user'

const loading = ref(false)
const varietyList = ref([])
const form = ref({ varietyId: '', quantity: '', unitPrice: '', origin: '', listingDate: '', description: '' })

async function handlePublish() {
  if (!form.value.varietyId) { ElMessage.warning('请选择品种'); return }
  loading.value = true
  try {
    await farmerPublishSupply({ ...form.value, userId: userStore.user.id })
    ElMessage.success('发布成功，等待审核')
    form.value = { varietyId: '', quantity: '', unitPrice: '', origin: '', listingDate: '', description: '' }
  } catch (e) { ElMessage.error(e.message) } finally { loading.value = false }
}

onMounted(async () => {
  const res = await farmerVarietyList()
  varietyList.value = res.data
})
</script>