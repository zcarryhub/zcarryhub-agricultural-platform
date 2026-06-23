<template>
  <div>
    <h2>用户管理</h2>
    <el-table :data="userList" style="margin-top: 20px;" border>
      <el-table-column prop="account" label="账号" />
      <el-table-column label="角色">
        <template #default="{ row }">{{ row.role === 'farmer' ? '农户' : row.role === 'buyer' ? '采购商' : '管理员' }}</template>
      </el-table-column>
      <el-table-column prop="phone" label="联系方式" />
      <el-table-column prop="createTime" label="注册时间" />
      <el-table-column label="操作" width="180">
        <template #default="{ row }">
          <el-button size="small" @click="viewDetail(row)">详情</el-button>
          <el-button size="small" :type="row.status === 1 ? 'danger' : 'success'" @click="toggleStatus(row)">
            {{ row.status === 1 ? '禁用' : '启用' }}
          </el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination style="margin-top: 20px; text-align: right;" :total="total" :page-size="10" @current-change="loadData" />

    <el-dialog v-model="detailVisible" title="用户详情" width="500px">
      <el-descriptions :column="1" border>
        <el-descriptions-item label="账号">{{ detailData.account }}</el-descriptions-item>
        <el-descriptions-item label="角色">{{ detailData.role === 'farmer' ? '农户' : detailData.role === 'buyer' ? '采购商' : '管理员' }}</el-descriptions-item>
        <el-descriptions-item label="姓名">{{ detailData.name }}</el-descriptions-item>
        <el-descriptions-item label="联系电话">{{ detailData.phone }}</el-descriptions-item>
        <el-descriptions-item label="所在地区">{{ detailData.region }}</el-descriptions-item>
        <el-descriptions-item label="注册时间">{{ detailData.createTime }}</el-descriptions-item>
        <el-descriptions-item label="状态">{{ detailData.status === 1 ? '正常' : '禁用' }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { adminUserList, adminDisableUser, adminEnableUser } from '../../api'

const userList = ref([])
const total = ref(0)
const detailVisible = ref(false)
const detailData = ref({})

async function loadData(page = 1) {
  const res = await adminUserList(page, 10)
  userList.value = res.data.records
  total.value = res.data.total
}

function viewDetail(row) {
  detailData.value = row
  detailVisible.value = true
}

async function toggleStatus(row) {
  const action = row.status === 1 ? '禁用' : '启用'
  await ElMessageBox.confirm(`确定${action}该用户？`, '提示')
  if (row.status === 1) {
    await adminDisableUser(row.id)
  } else {
    await adminEnableUser(row.id)
  }
  ElMessage.success(`${action}成功`)
  loadData()
}

onMounted(() => loadData())
</script>