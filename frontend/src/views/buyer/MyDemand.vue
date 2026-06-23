<template>
  <div>
    <h2>我的需求</h2>
    <el-table :data="demandList" style="margin-top: 20px;" border>
      <el-table-column prop="varietyName" label="品种" />
      <el-table-column prop="quantity" label="需求量（吨）" />
      <el-table-column label="期望价（元/斤）">
        <template #default="{ row }">{{ row.expectedPrice }}</template>
      </el-table-column>
      <el-table-column prop="deliveryTime" label="收货时间" />
      <el-table-column label="状态">
        <template #default="{ row }">
          <el-tag :type="statusType(row.status)">{{ statusLabel(row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="180">
        <template #default="{ row }">
          <el-button size="small" @click="handleEdit(row)">编辑</el-button>
          <el-button size="small" type="danger" @click="handleClose(row.id)">关闭</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination style="margin-top: 20px; text-align: right;" :total="total" :page-size="10" @current-change="loadData" />

    <el-dialog v-model="editVisible" title="编辑需求" width="500px">
      <el-form :model="editForm" label-width="100px">
        <el-form-item label="需求数量">
          <el-input v-model="editForm.quantity" placeholder="请输入数量，单位：吨" />
        </el-form-item>
        <el-form-item label="期望价格">
          <el-input v-model="editForm.expectedPrice" placeholder="请输入期望价格，单位：元/斤" />
        </el-form-item>
        <el-form-item label="收货地址">
          <el-input v-model="editForm.deliveryAddress" placeholder="请输入收货地址" />
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="editForm.remarks" type="textarea" placeholder="请补充其他需求" />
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
import { buyerMyDemand, buyerEditDemand, buyerCloseDemand } from '../../api'
import { userStore } from '../../stores/user'

const demandList = ref([])
const total = ref(0)
const editVisible = ref(false)
const editForm = ref({})

function statusLabel(status) {
  const map = { pending: '待审核', active: '进行中', closed: '已关闭', rejected: '已驳回' }
  return map[status] || status
}
function statusType(status) {
  const map = { pending: 'warning', active: 'success', closed: 'info', rejected: 'danger' }
  return map[status] || ''
}

async function loadData(page = 1) {
  const res = await buyerMyDemand(userStore.user.id, page, 10)
  demandList.value = res.data.records
  total.value = res.data.total
}

function handleEdit(row) {
  editForm.value = { ...row }
  editVisible.value = true
}

async function submitEdit() {
  await buyerEditDemand(editForm.value)
  ElMessage.success('编辑成功')
  editVisible.value = false
  loadData()
}

async function handleClose(id) {
  await ElMessageBox.confirm('确定关闭该需求？', '提示')
  await buyerCloseDemand(id)
  ElMessage.success('关闭成功')
  loadData()
}

onMounted(() => loadData())
</script>