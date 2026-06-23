<template>
  <div>
    <h2>留言管理</h2>
    <div style="margin-top: 20px;">
      <el-timeline>
        <el-timeline-item v-for="msg in messageList" :key="msg.id" :timestamp="msg.createTime" placement="top">
          <el-card shadow="hover">
            <div>
              <strong>{{ msg.fromUserId === userStore.user.id ? '我' : (msg.fromUserRole === 'farmer' ? '农户 ' : '采购商 ') + msg.fromUserName }}</strong>
            </div>
            <div style="margin-top: 5px; color: #333;">{{ msg.content }}</div>
          </el-card>
        </el-timeline-item>
      </el-timeline>
    </div>
    <el-card style="margin-top: 20px;">
      <el-form :model="msgForm" label-width="80px">
        <el-form-item label="发送内容">
          <el-input v-model="msgForm.content" type="textarea" placeholder="请输入留言内容" />
        </el-form-item>
        <el-form-item label="接收人">
          <el-select v-model="msgForm.toUserId" placeholder="请选择接收人" style="width: 100%;">
            <el-option v-for="msg in contacts" :key="msg.userId" :label="msg.userName + ' (' + (msg.userRole === 'farmer' ? '农户' : '采购商') + ')'" :value="msg.userId" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="sendMessage">发送</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { ElMessage } from 'element-plus'
import { farmerMessageList, farmerSendMessage } from '../../api'
import { userStore } from '../../stores/user'

const messageList = ref([])
const msgForm = ref({ content: '', toUserId: null })

const contacts = computed(() => {
  const set = new Map()
  messageList.value.forEach(m => {
    if (m.fromUserId !== userStore.user.id) {
      set.set(m.fromUserId, { userId: m.fromUserId, userName: m.fromUserName, userRole: m.fromUserRole })
    }
    if (m.toUserId !== userStore.user.id) {
      set.set(m.toUserId, { userId: m.toUserId, userName: m.toUserName, userRole: m.toUserRole })
    }
  })
  return Array.from(set.values())
})

async function loadData() {
  const res = await farmerMessageList(userStore.user.id)
  messageList.value = res.data
}

async function sendMessage() {
  if (!msgForm.value.content || !msgForm.value.toUserId) {
    ElMessage.warning('请填写内容并选择接收人')
    return
  }
  await farmerSendMessage({
    fromUserId: userStore.user.id,
    toUserId: msgForm.value.toUserId,
    content: msgForm.value.content
  })
  ElMessage.success('发送成功')
  msgForm.value.content = ''
  loadData()
}

onMounted(() => loadData())
</script>