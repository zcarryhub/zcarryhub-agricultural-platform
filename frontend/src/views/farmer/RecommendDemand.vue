<template>
  <div>
    <h2>推荐需求</h2>
    <el-table :data="demandList" style="margin-top: 20px;" border>
      <el-table-column prop="varietyName" label="品种" />
      <el-table-column prop="quantity" label="需求量（吨）" />
      <el-table-column label="期望价（元/斤）">
        <template #default="{ row }">{{ row.expectedPrice }}</template>
      </el-table-column>
      <el-table-column prop="deliveryAddress" label="收货地" />
      <el-table-column label="操作" width="200">
        <template #default="{ row }">
          <el-button size="small" @click="viewDetail(row)">查看详情</el-button>
          <el-button size="small" type="primary" @click="openMessage(row)">留言对接</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination style="margin-top: 20px; text-align: right;" :total="total" :page-size="10" @current-change="loadData" />

    <el-dialog v-model="msgVisible" title="留言对接" width="500px">
      <el-form :model="msgForm" label-width="80px">
        <el-form-item label="留言内容">
          <el-input v-model="msgForm.content" type="textarea" placeholder="请输入留言内容" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="msgVisible = false">取消</el-button>
        <el-button type="primary" @click="sendMsg">发送</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="detailVisible" title="需求详情" width="500px">
      <el-descriptions :column="1" border>
        <el-descriptions-item label="品种">{{ detailData.varietyName }}</el-descriptions-item>
        <el-descriptions-item label="需求量">{{ detailData.quantity }}吨</el-descriptions-item>
        <el-descriptions-item label="期望价">{{ detailData.expectedPrice }}元/斤</el-descriptions-item>
        <el-descriptions-item label="收货地">{{ detailData.deliveryAddress }}</el-descriptions-item>
        <el-descriptions-item label="收货时间">{{ detailData.deliveryTime }}</el-descriptions-item>
        <el-descriptions-item label="备注">{{ detailData.remarks }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { farmerRecommendDemand, farmerSendMessage } from '../../api'
import { userStore } from '../../stores/user'

const demandList = ref([])
const total = ref(0)
const msgVisible = ref(false)
const detailVisible = ref(false)
const detailData = ref({})
const msgForm = ref({ content: '', toUserId: null, relatedId: null, relatedType: 'demand' })

async function loadData(page = 1) {
  const res = await farmerRecommendDemand(userStore.user.id, page, 10)
  demandList.value = res.data.records
  total.value = res.data.total
}

function viewDetail(row) {
  detailData.value = row
  detailVisible.value = true
}

function openMessage(row) {
  msgForm.value.toUserId = row.userId
  msgForm.value.relatedId = row.id
  msgForm.value.content = ''
  msgVisible.value = true
}

async function sendMsg() {
  await farmerSendMessage({
    fromUserId: userStore.user.id,
    toUserId: msgForm.value.toUserId,
    relatedId: msgForm.value.relatedId,
    relatedType: msgForm.value.relatedType,
    content: msgForm.value.content
  })
  ElMessage.success('留言发送成功')
  msgVisible.value = false
}

onMounted(() => loadData())
</script>