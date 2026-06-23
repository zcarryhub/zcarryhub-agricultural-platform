<template>
  <div style="height: 100vh; display: flex; justify-content: center; align-items: center; background-color: #f5f5f5;">
    <el-card style="width: 400px; border-radius: 10px;">
      <h2 style="text-align: center; color: #1a3a6b;">农产品供需匹配平台</h2>
      <el-form :model="form" label-width="80px" style="margin-top: 30px;">
        <el-form-item label="账号">
          <el-input v-model="form.account" placeholder="请输入账号" />
        </el-form-item>
        <el-form-item label="密码">
          <el-input v-model="form.password" type="password" placeholder="请输入密码" show-password />
        </el-form-item>
        <el-form-item label="角色">
          <el-radio-group v-model="form.role">
            <el-radio label="admin">管理员</el-radio>
            <el-radio label="farmer">农户</el-radio>
            <el-radio label="buyer">采购商</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" style="width: 100%;" @click="handleLogin" :loading="loading">登录</el-button>
        </el-form-item>
      </el-form>
      <div class="login-footer">
        Powered by <a href="https://zcarry.cn" target="_blank">ZcarryHub</a>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { login } from '../../api'
import { userStore } from '../../stores/user'

const router = useRouter()
const loading = ref(false)
const form = ref({
  account: '',
  password: '',
  role: 'farmer'
})

async function handleLogin() {
  if (!form.value.account || !form.value.password) {
    ElMessage.warning('请输入账号和密码')
    return
  }
  loading.value = true
  try {
    const res = await login(form.value)
    userStore.setUser(res.data)
    ElMessage.success('登录成功')
    if (res.data.role === 'admin') {
      router.push('/admin/dashboard')
    } else if (res.data.role === 'farmer') {
      router.push('/farmer/dashboard')
    } else {
      router.push('/buyer/dashboard')
    }
  } catch (e) {
    ElMessage.error(e.message || '登录失败')
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-footer {
  text-align: center;
  margin-top: 10px;
  font-size: 12px;
  color: #999;
}
.login-footer a {
  color: #2E7D32;
  text-decoration: none;
  font-weight: 600;
}
.login-footer a:hover {
  text-decoration: underline;
}
</style>