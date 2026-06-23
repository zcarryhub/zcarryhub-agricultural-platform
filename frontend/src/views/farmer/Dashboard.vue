<template>
  <div>
    <h2>个人首页</h2>
    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="8">
        <el-card shadow="hover" style="text-align: center;">
          <div style="font-size: 36px; color: #409eff;">{{ dashboard.mySupply }}</div>
          <div style="color: #999; margin-top: 10px;">我的供应</div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card shadow="hover" style="text-align: center;">
          <div style="font-size: 36px; color: #e6a23c;">{{ dashboard.pendingReview }}</div>
          <div style="color: #999; margin-top: 10px;">待审核</div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card shadow="hover" style="text-align: center;">
          <div style="font-size: 36px; color: #67c23a;">{{ dashboard.completed }}</div>
          <div style="color: #999; margin-top: 10px;">已上架</div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { farmerDashboard } from '../../api'
import { userStore } from '../../stores/user'

const dashboard = ref({ mySupply: 0, pendingReview: 0, completed: 0 })

onMounted(async () => {
  const res = await farmerDashboard(userStore.user.id)
  dashboard.value = res.data
})
</script>