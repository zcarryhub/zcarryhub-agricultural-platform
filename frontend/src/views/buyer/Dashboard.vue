<template>
  <div>
    <h2>个人首页</h2>
    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="8">
        <el-card shadow="hover" style="text-align: center;">
          <div style="font-size: 36px; color: #409eff;">{{ dashboard.myDemand }}</div>
          <div style="color: #999; margin-top: 10px;">我的需求</div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card shadow="hover" style="text-align: center;">
          <div style="font-size: 36px; color: #67c23a;">{{ dashboard.matched }}</div>
          <div style="color: #999; margin-top: 10px;">已匹配</div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card shadow="hover" style="text-align: center;">
          <div style="font-size: 36px; color: #e6a23c;">{{ dashboard.intendedSource }}</div>
          <div style="color: #999; margin-top: 10px;">意向货源</div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { buyerDashboard } from '../../api'
import { userStore } from '../../stores/user'

const dashboard = ref({ myDemand: 0, matched: 0, intendedSource: 0 })

onMounted(async () => {
  const res = await buyerDashboard(userStore.user.id)
  dashboard.value = res.data
})
</script>