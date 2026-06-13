// 导入Vue Router的工厂函数
import { createRouter, createWebHistory } from 'vue-router'
// 导入页面组件
import Login from '../views/Login.vue'
import DroneManagement from '../views/DroneManagement.vue'

/**
 * 路由配置数组
 * 定义URL路径与组件的映射关系
 */
const routes = [
  {
    path: '/',           // 根路径
    redirect: '/login'   // 重定向到登录页
  },
  {
    path: '/login',      // 登录页路径
    name: 'Login',       // 路由名称，可用于编程式导航
    component: Login     // 对应的组件
  },
  {
    path: '/drones',     // 无人机管理页路径
    name: 'DroneManagement',
    component: DroneManagement,
    meta: { requiresAuth: true }  // 元信息：需要认证才能访问
  }
]

/**
 * 创建路由器实例
 * createWebHistory() 使用HTML5 History模式，URL不带#
 */
const router = createRouter({
  history: createWebHistory(),  // History模式
  routes  // 路由配置
})

/**
 * 全局前置路由守卫
 * 每次路由跳转前都会执行这个函数
 * 
 * @param to 即将要进入的目标路由
 * @param from 当前所在的路由
 * @param next 必须调用的函数，用于继续导航
 */
router.beforeEach((to, from, next) => {
  // 从localStorage获取Token
  const token = localStorage.getItem('token')
  
  if (to.meta.requiresAuth && !token) {
    // 如果要访问的页面需要认证，但没有Token
    // 强制跳转到登录页
    next('/login')
  } else if (to.path === '/login' && token) {
    // 如果已经登录，却访问登录页
    // 跳转到管理页面，避免重复登录
    next('/drones')
  } else {
    // 其他情况，正常放行
    next()
  }
})

// 导出路由器实例
export default router
