<template>
  <div>
    <h2>控制台</h2>
    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="6">
        <el-card shadow="hover" style="text-align: center;">
          <div style="font-size: 36px; color: #409eff;">{{ dashboard.totalUsers }}</div>
          <div style="color: #999; margin-top: 10px;">总用户数</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" style="text-align: center;">
          <div style="font-size: 36px; color: #67c23a;">{{ dashboard.totalSupply }}</div>
          <div style="color: #999; margin-top: 10px;">总供应数</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" style="text-align: center;">
          <div style="font-size: 36px; color: #e6a23c;">{{ dashboard.totalDemand }}</div>
          <div style="color: #999; margin-top: 10px;">总需求数</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" style="text-align: center;">
          <div style="font-size: 36px; color: #f56c6c;">{{ dashboard.todayMatch }}</div>
          <div style="color: #999; margin-top: 10px;">今日匹配数</div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { adminDashboard } from '../../api'

const dashboard = ref({ totalUsers: 0, totalSupply: 0, totalDemand: 0, todayMatch: 0 })

onMounted(async () => {
  const res = await adminDashboard()
  dashboard.value = res.data
})
</script>