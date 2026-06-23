<template>
  <el-container style="height: 100vh; flex-direction: column;">
    <el-header style="background-color: #1a3a6b; display: flex; justify-content: space-between; align-items: center; padding: 0 20px;">
      <span style="color: white; font-size: 18px; font-weight: bold;">农产品供需匹配平台</span>
      <div style="display: flex; align-items: center; gap: 15px;">
        <span style="color: white;">管理员</span>
        <el-button size="small" @click="logout">退出</el-button>
      </div>
    </el-header>
    <el-container style="flex: 1; overflow: hidden;">
      <el-aside width="200px" style="background-color: #1a3a6b;">
        <el-menu :default-active="activeMenu" router background-color="#1a3a6b" text-color="#ccc" active-text-color="#409eff">
          <el-menu-item index="/admin/dashboard">控制台</el-menu-item>
          <el-menu-item index="/admin/review">信息审核</el-menu-item>
          <el-menu-item index="/admin/userManage">用户管理</el-menu-item>
          <el-menu-item index="/admin/supplyManage">供应管理</el-menu-item>
          <el-menu-item index="/admin/demandManage">需求管理</el-menu-item>
          <el-menu-item index="/admin/statistics">数据统计</el-menu-item>
          <el-menu-item index="/admin/settings">系统设置</el-menu-item>
        </el-menu>
      </el-aside>
      <el-main style="background-color: #f5f5f5; padding: 20px; overflow: auto; display: flex; flex-direction: column;">
        <div style="flex: 1;">
          <router-view />
        </div>
        <div class="footer-brand">
          Powered by <a href="https://zcarry.cn" target="_blank">ZcarryHub</a>
          · <a href="https://zcarry.cn" target="_blank">zcarry.cn</a>
          · Java 源码分享平台
        </div>
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { userStore } from '../stores/user'

const route = useRoute()
const router = useRouter()
const activeMenu = computed(() => route.path)

function logout() {
  userStore.logout()
  router.push('/login')
}
</script>

<style scoped>
.footer-brand {
  text-align: center;
  padding: 12px 0 4px;
  font-size: 12px;
  color: #999;
  border-top: 1px solid #e8e8e8;
  margin-top: 16px;
}
.footer-brand a {
  color: #2E7D32;
  text-decoration: none;
  font-weight: 600;
}
.footer-brand a:hover {
  text-decoration: underline;
}
</style>
