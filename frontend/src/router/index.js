import { createRouter, createWebHistory } from 'vue-router'
import { userStore } from '../stores/user'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/login/Login.vue')
  },
  // 农户端
  {
    path: '/farmer',
    component: () => import('../layout/FarmerLayout.vue'),
    meta: { role: 'farmer' },
    children: [
      { path: '', redirect: '/farmer/dashboard' },
      { path: 'dashboard', name: 'FarmerDashboard', component: () => import('../views/farmer/Dashboard.vue') },
      { path: 'mySupply', name: 'FarmerMySupply', component: () => import('../views/farmer/MySupply.vue') },
      { path: 'publishSupply', name: 'FarmerPublishSupply', component: () => import('../views/farmer/PublishSupply.vue') },
      { path: 'recommendDemand', name: 'FarmerRecommendDemand', component: () => import('../views/farmer/RecommendDemand.vue') },
      { path: 'message', name: 'FarmerMessage', component: () => import('../views/farmer/Message.vue') },
      { path: 'profile', name: 'FarmerProfile', component: () => import('../views/farmer/Profile.vue') }
    ]
  },
  // 采购商端
  {
    path: '/buyer',
    component: () => import('../layout/BuyerLayout.vue'),
    meta: { role: 'buyer' },
    children: [
      { path: '', redirect: '/buyer/dashboard' },
      { path: 'dashboard', name: 'BuyerDashboard', component: () => import('../views/buyer/Dashboard.vue') },
      { path: 'myDemand', name: 'BuyerMyDemand', component: () => import('../views/buyer/MyDemand.vue') },
      { path: 'publishDemand', name: 'BuyerPublishDemand', component: () => import('../views/buyer/PublishDemand.vue') },
      { path: 'recommendSupply', name: 'BuyerRecommendSupply', component: () => import('../views/buyer/RecommendSupply.vue') },
      { path: 'message', name: 'BuyerMessage', component: () => import('../views/buyer/Message.vue') },
      { path: 'profile', name: 'BuyerProfile', component: () => import('../views/buyer/Profile.vue') }
    ]
  },
  // 管理员端
  {
    path: '/admin',
    component: () => import('../layout/AdminLayout.vue'),
    meta: { role: 'admin' },
    children: [
      { path: '', redirect: '/admin/dashboard' },
      { path: 'dashboard', name: 'AdminDashboard', component: () => import('../views/admin/Dashboard.vue') },
      { path: 'review', name: 'AdminReview', component: () => import('../views/admin/Review.vue') },
      { path: 'userManage', name: 'AdminUserManage', component: () => import('../views/admin/UserManage.vue') },
      { path: 'supplyManage', name: 'AdminSupplyManage', component: () => import('../views/admin/SupplyManage.vue') },
      { path: 'demandManage', name: 'AdminDemandManage', component: () => import('../views/admin/DemandManage.vue') },
      { path: 'statistics', name: 'AdminStatistics', component: () => import('../views/admin/Statistics.vue') },
      { path: 'settings', name: 'AdminSettings', component: () => import('../views/admin/Settings.vue') }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  if (to.path === '/login') {
    next()
    return
  }
  if (!userStore.user) {
    next('/login')
    return
  }
  next()
})

export default router