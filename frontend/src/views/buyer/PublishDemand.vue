<template>
  <div>
    <h2>发布需求</h2>
    <el-card style="margin-top: 20px;">
      <el-form :model="form" label-width="120px">
        <el-form-item label="需求品种">
          <el-select v-model="form.varietyId" placeholder="请选择品种" style="width: 100%;">
            <el-option v-for="v in varietyList" :key="v.id" :label="v.name" :value="v.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="需求数量">
          <el-input v-model="form.quantity" placeholder="请输入数量，单位：吨" />
        </el-form-item>
        <el-form-item label="期望价格">
          <el-input v-model="form.expectedPrice" placeholder="请输入期望价格，单位：元/斤" />
        </el-form-item>
        <el-form-item label="收货地址">
          <el-input v-model="form.deliveryAddress" placeholder="请输入收货地址" />
        </el-form-item>
        <el-form-item label="收货时间">
          <el-date-picker v-model="form.deliveryTime" type="date" placeholder="选择收货时间" value-format="YYYY-MM-DD" style="width: 100%;" />
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="form.remarks" type="textarea" placeholder="请补充其他需求" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handlePublish" :loading="loading">提交需求</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { buyerPublishDemand, buyerVarietyList } from '../../api'
import { userStore } from '../../stores/user'

const loading = ref(false)
const varietyList = ref([])
const form = ref({
  varietyId: '', quantity: '', expectedPrice: '', deliveryAddress: '', deliveryTime: '', remarks: ''
})

onMounted(async () => {
  const res = await buyerVarietyList()
  varietyList.value = res.data
})

async function handlePublish() {
  loading.value = true
  try {
    await buyerPublishDemand({ userId: userStore.user.id, ...form.value })
    ElMessage.success('发布成功，等待审核')
    form.value = { varietyId: '', quantity: '', expectedPrice: '', deliveryAddress: '', deliveryTime: '', remarks: '' }
  } catch (e) {
    ElMessage.error(e.message)
  } finally {
    loading.value = false
  }
}
</script>