<template>
  <div>
    <h2>信息审核</h2>
    <el-table :data="reviewList" style="margin-top: 20px;" border>
      <el-table-column prop="title" label="内容标题" />
      <el-table-column prop="type" label="信息类型" />
      <el-table-column prop="publisher" label="发布人" />
      <el-table-column prop="publishTime" label="发布时间" />
      <el-table-column label="审核状态">
        <template #default="{ row }">
          <el-tag type="warning">{{ row.status }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="220">
        <template #default="{ row }">
          <el-button size="small" type="success" @click="handleApprove(row)">通过</el-button>
          <el-button size="small" type="danger" @click="handleReject(row)">驳回</el-button>
          <el-button size="small" @click="viewDetail(row)">详情</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="detailVisible" title="审核详情" width="500px">
      <el-descriptions :column="1" border>
        <el-descriptions-item label="标题">{{ detailData.title }}</el-descriptions-item>
        <el-descriptions-item label="类型">{{ detailData.type }}</el-descriptions-item>
        <el-descriptions-item label="发布人">{{ detailData.publisher }}</el-descriptions-item>
        <el-descriptions-item label="发布时间">{{ detailData.publishTime }}</el-descriptions-item>
        <el-descriptions-item label="状态">{{ detailData.status }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { adminReviewList, adminApprove, adminReject } from '../../api'

const reviewList = ref([])
const detailVisible = ref(false)
const detailData = ref({})

async function loadData() {
  const res = await adminReviewList(1, 100)
  reviewList.value = res.data.records
}

function viewDetail(row) {
  detailData.value = row
  detailVisible.value = true
}

async function handleApprove(row) {
  await ElMessageBox.confirm('确定通过审核？', '提示')
  await adminApprove(row.infoType, row.id)
  ElMessage.success('审核通过')
  loadData()
}

async function handleReject(row) {
  await ElMessageBox.confirm('确定驳回？', '提示')
  await adminReject(row.infoType, row.id)
  ElMessage.success('已驳回')
  loadData()
}

onMounted(() => loadData())
</script>