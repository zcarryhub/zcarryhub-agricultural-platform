<template>
  <div>
    <h2>供应管理</h2>
    <el-table :data="supplyList" style="margin-top: 20px;" border>
      <el-table-column prop="varietyName" label="品种" />
      <el-table-column prop="quantity" label="数量（吨）" />
      <el-table-column label="单价（元/斤）">
        <template #default="{ row }">{{ row.unitPrice }}</template>
      </el-table-column>
      <el-table-column prop="origin" label="产地" />
      <el-table-column label="状态">
        <template #default="{ row }">
          <el-tag :type="statusType(row.status)">{{ statusLabel(row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="180">
        <template #default="{ row }">
          <el-button size="small" @click="viewDetail(row)">详情</el-button>
          <el-button size="small" type="danger" @click="handleForceRemove(row.id)">强制下架</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination style="margin-top: 20px; text-align: right;" :total="total" :page-size="10" @current-change="loadData" />

    <el-dialog v-model="detailVisible" title="供应详情" width="500px">
      <el-descriptions :column="1" border>
        <el-descriptions-item label="品种">{{ detailData.varietyName }}</el-descriptions-item>
        <el-descriptions-item label="数量">{{ detailData.quantity }}吨</el-descriptions-item>
        <el-descriptions-item label="单价">{{ detailData.unitPrice }}元/斤</el-descriptions-item>
        <el-descriptions-item label="产地">{{ detailData.origin }}</el-descriptions-item>
        <el-descriptions-item label="上市时间">{{ detailData.listingDate }}</el-descriptions-item>
        <el-descriptions-item label="描述">{{ detailData.description }}</el-descriptions-item>
        <el-descriptions-item label="状态">{{ statusLabel(detailData.status) }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { adminSupplyList, adminForceRemoveSupply } from '../../api'

const supplyList = ref([])
const total = ref(0)
const detailVisible = ref(false)
const detailData = ref({})

function statusLabel(s) {
  const map = { pending: '待审核', listed: '已上架', unlisted: '已下架', rejected: '已驳回' }
  return map[s] || s
}
function statusType(s) {
  const map = { pending: 'warning', listed: 'success', unlisted: 'info', rejected: 'danger' }
  return map[s] || ''
}

async function loadData(page = 1) {
  const res = await adminSupplyList(page, 10)
  supplyList.value = res.data.records
  total.value = res.data.total
}

function viewDetail(row) {
  detailData.value = row
  detailVisible.value = true
}

async function handleForceRemove(id) {
  await ElMessageBox.confirm('确定强制下架？', '提示')
  await adminForceRemoveSupply(id)
  ElMessage.success('已强制下架')
  loadData()
}

onMounted(() => loadData())
</script>