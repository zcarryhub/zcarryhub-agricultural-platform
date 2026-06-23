import { reactive } from 'vue'

export const userStore = reactive({
  user: JSON.parse(localStorage.getItem('user') || 'null'),
  setUser(data) {
    this.user = data
    localStorage.setItem('user', JSON.stringify(data))
  },
  logout() {
    this.user = null
    localStorage.removeItem('user')
  }
})