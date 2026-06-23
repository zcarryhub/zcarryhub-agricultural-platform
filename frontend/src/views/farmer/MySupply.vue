<template>
  <div>
    <h2>我的供应</h2>
    <el-table :data="supplyList" style="margin-top: 20px;" border>
      <el-table-column prop="varietyName" label="品种" />
      <el-table-column prop="quantity" label="数量（吨）" />
      <el-table-column label="单价（元/斤）">
        <template #default="{ row }">{{ row.unitPrice }}</template>
      </el-table-column>
      <el-table-column prop="listingDate" label="上市时间" />
      <el-table-column label="状态">
        <template #default="{ row }">
          <el-tag :type="statusType(row.status)">{{ statusLabel(row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="180">
        <template #default="{ row }">
          <el-button size="small" @click="handleEdit(row)">编辑</el-button>
          <el-button size="small" type="danger" @click="handleUnlist(row.id)">下架</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination style="margin-top: 20px; text-align: right;" :total="total" :page-size="10" @current-change="loadData" />

    <el-dialog v-model="editVisible" title="编辑供应" width="500px">
      <el-form :model="editForm" label-width="100px">
        <el-form-item label="供应数量">
          <el-input v-model="editForm.quantity" placeholder="请输入数量，单位：吨" />
        </el-form-item>
        <el-form-item label="单价">
          <el-input v-model="editForm.unitPrice" placeholder="请输入单价，单位：元/斤" />
        </el-form-item>
        <el-form-item label="产地">
          <el-input v-model="editForm.origin" placeholder="请输入产地" />
        </el-form-item>
        <el-form-item label="产品描述">
          <el-input v-model="editForm.description" type="textarea" placeholder="请描述产品详情" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="editVisible = false">取消</el-button>
        <el-button type="primary" @click="submitEdit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { farmerMySupply, farmerEditSupply, farmerUnlistSupply } from '../../api'
import { userStore } from '../../stores/user'

const supplyList = ref([])
const total = ref(0)
const editVisible = ref(false)
const editForm = ref({})

function statusLabel(status) {
  const map = { pending: '待审核', listed: '已上架', unlisted: '已下架', rejected: '已驳回' }
  return map[status] || status
}
function statusType(status) {
  const map = { pending: 'warning', listed: 'success', unlisted: 'info', rejected: 'danger' }
  return map[status] || ''
}

async function loadData(page = 1) {
  const res = await farmerMySupply(userStore.user.id, page, 10)
  supplyList.value = res.data.records
  total.value = res.data.total
}

function handleEdit(row) {
  editForm.value = { ...row }
  editVisible.value = true
}

async function submitEdit() {
  await farmerEditSupply(editForm.value)
  ElMessage.success('编辑成功')
  editVisible.value = false
  loadData()
}

async function handleUnlist(id) {
  await ElMessageBox.confirm('确定下架该供应？', '提示')
  await farmerUnlistSupply(id)
  ElMessage.success('下架成功')
  loadData()
}

onMounted(() => loadData())
</script>