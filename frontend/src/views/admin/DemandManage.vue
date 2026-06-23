<template>
  <div>
    <h2>需求管理</h2>
    <el-table :data="demandList" style="margin-top: 20px;" border>
      <el-table-column prop="varietyName" label="品种" />
      <el-table-column prop="quantity" label="需求量（吨）" />
      <el-table-column label="期望价（元/斤）">
        <template #default="{ row }">{{ row.expectedPrice }}</template>
      </el-table-column>
      <el-table-column prop="deliveryAddress" label="收货地" />
      <el-table-column label="状态">
        <template #default="{ row }">
          <el-tag :type="statusType(row.status)">{{ statusLabel(row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="180">
        <template #default="{ row }">
          <el-button size="small" @click="viewDetail(row)">详情</el-button>
          <el-button size="small" type="danger" @click="handleForceClose(row.id)">强制关闭</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination style="margin-top: 20px; text-align: right;" :total="total" :page-size="10" @current-change="loadData" />

    <el-dialog v-model="detailVisible" title="需求详情" width="500px">
      <el-descriptions :column="1" border>
        <el-descriptions-item label="品种">{{ detailData.varietyName }}</el-descriptions-item>
        <el-descriptions-item label="需求量">{{ detailData.quantity }}吨</el-descriptions-item>
        <el-descriptions-item label="期望价">{{ detailData.expectedPrice }}元/斤</el-descriptions-item>
        <el-descriptions-item label="收货地">{{ detailData.deliveryAddress }}</el-descriptions-item>
        <el-descriptions-item label="收货时间">{{ detailData.deliveryTime }}</el-descriptions-item>
        <el-descriptions-item label="备注">{{ detailData.remarks }}</el-descriptions-item>
        <el-descriptions-item label="状态">{{ statusLabel(detailData.status) }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { adminDemandList, adminForceCloseDemand } from '../../api'

const demandList = ref([])
const total = ref(0)
const detailVisible = ref(false)
const detailData = ref({})

function statusLabel(s) {
  const map = { pending: '待审核', active: '进行中', closed: '已关闭', rejected: '已驳回' }
  return map[s] || s
}
function statusType(s) {
  const map = { pending: 'warning', active: 'success', closed: 'info', rejected: 'danger' }
  return map[s] || ''
}

async function loadData(page = 1) {
  const res = await adminDemandList(page, 10)
  demandList.value = res.data.records
  total.value = res.data.total
}

function viewDetail(row) {
  detailData.value = row
  detailVisible.value = true
}

async function handleForceClose(id) {
  await ElMessageBox.confirm('确定强制关闭？', '提示')
  await adminForceCloseDemand(id)
  ElMessage.success('已强制关闭')
  loadData()
}

onMounted(() => loadData())
</script>