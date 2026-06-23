import request from '../utils/request'

// 登录
export function login(data) {
  return request.post('/login', data)
}

// ===== 农户端 =====
export function farmerDashboard(userId) {
  return request.get(`/farmer/dashboard/${userId}`)
}
export function farmerPublishSupply(data) {
  return request.post('/farmer/supply/publish', data)
}
export function farmerMySupply(userId, page = 1, size = 10) {
  return request.get(`/farmer/supply/list/${userId}`, { params: { page, size } })
}
export function farmerEditSupply(data) {
  return request.post('/farmer/supply/edit', data)
}
export function farmerUnlistSupply(id) {
  return request.post(`/farmer/supply/unlist/${id}`)
}
export function farmerRecommendDemand(userId, page = 1, size = 10) {
  return request.get(`/farmer/recommend/demand/${userId}`, { params: { page, size } })
}
export function farmerMessageList(userId) {
  return request.get(`/farmer/message/list/${userId}`)
}
export function farmerSendMessage(data) {
  return request.post('/farmer/message/send', data)
}
export function farmerGetProfile(userId) {
  return request.get(`/farmer/profile/${userId}`)
}
export function farmerUpdateProfile(data) {
  return request.post('/farmer/profile/update', data)
}
export function farmerVarietyList() {
  return request.get('/farmer/variety/list')
}

// ===== 采购商端 =====
export function buyerDashboard(userId) {
  return request.get(`/buyer/dashboard/${userId}`)
}
export function buyerPublishDemand(data) {
  return request.post('/buyer/demand/publish', data)
}
export function buyerMyDemand(userId, page = 1, size = 10) {
  return request.get(`/buyer/demand/list/${userId}`, { params: { page, size } })
}
export function buyerEditDemand(data) {
  return request.post('/buyer/demand/edit', data)
}
export function buyerCloseDemand(id) {
  return request.post(`/buyer/demand/close/${id}`)
}
export function buyerRecommendSupply(userId, page = 1, size = 10) {
  return request.get(`/buyer/recommend/supply/${userId}`, { params: { page, size } })
}
export function buyerMessageList(userId) {
  return request.get(`/buyer/message/list/${userId}`)
}
export function buyerSendMessage(data) {
  return request.post('/buyer/message/send', data)
}
export function buyerGetProfile(userId) {
  return request.get(`/buyer/profile/${userId}`)
}
export function buyerUpdateProfile(data) {
  return request.post('/buyer/profile/update', data)
}
export function buyerVarietyList() {
  return request.get('/buyer/variety/list')
}

// ===== 管理员端 =====
export function adminDashboard() {
  return request.get('/admin/dashboard')
}
export function adminReviewList(page = 1, size = 10) {
  return request.get('/admin/review/list', { params: { page, size } })
}
export function adminApprove(type, id) {
  return request.post(`/admin/review/approve/${type}/${id}`)
}
export function adminReject(type, id) {
  return request.post(`/admin/review/reject/${type}/${id}`)
}
export function adminUserList(page = 1, size = 10) {
  return request.get('/admin/user/list', { params: { page, size } })
}
export function adminDisableUser(id) {
  return request.post(`/admin/user/disable/${id}`)
}
export function adminEnableUser(id) {
  return request.post(`/admin/user/enable/${id}`)
}
export function adminSupplyList(page = 1, size = 10) {
  return request.get('/admin/supply/list', { params: { page, size } })
}
export function adminForceRemoveSupply(id) {
  return request.post(`/admin/supply/forceRemove/${id}`)
}
export function adminDemandList(page = 1, size = 10) {
  return request.get('/admin/demand/list', { params: { page, size } })
}
export function adminForceCloseDemand(id) {
  return request.post(`/admin/demand/forceClose/${id}`)
}
export function adminStatistics() {
  return request.get('/admin/statistics')
}
export function adminGetSettings() {
  return request.get('/admin/settings')
}
export function adminSaveSettings(data) {
  return request.post('/admin/settings', data)
}