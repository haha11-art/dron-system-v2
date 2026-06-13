<template>
  <!-- 
    登录/注册页面
    
    功能：
    1. 用户登录表单
    2. 用户注册表单
    3. 登录/注册模式切换
  -->
  <div class="login-container">
    <div class="login-box">
      <h2 class="login-title">无人机信息管理系统</h2>
      
      <!-- 
        登录表单
        v-if="!isRegister" 当isRegister为false时显示
      -->
      <form v-if="!isRegister" @submit.prevent="handleLogin">
        <div class="form-group">
          <label>用户名</label>
          <!-- required 表示必填字段 -->
          <input 
            v-model="loginForm.username" 
            type="text" 
            class="form-control" 
            placeholder="请输入用户名"
            required
          >
        </div>
        <div class="form-group">
          <label>密码</label>
          <input 
            v-model="loginForm.password" 
            type="password" 
            class="form-control" 
            placeholder="请输入密码"
            required
          >
        </div>
        <button type="submit" class="btn btn-primary btn-block">登 录</button>
        <p class="switch-text">
          还没有账号？<a href="#" @click.prevent="toggleMode">立即注册</a>
        </p>
      </form>
      
      <!-- 
        注册表单
        v-else 当isRegister为true时显示
      -->
      <form v-else @submit.prevent="handleRegister">
        <div class="form-group">
          <label>用户名</label>
          <input 
            v-model="registerForm.username" 
            type="text" 
            class="form-control" 
            placeholder="请输入用户名"
            required
          >
        </div>
        <div class="form-group">
          <label>密码</label>
          <input 
            v-model="registerForm.password" 
            type="password" 
            class="form-control" 
            placeholder="请输入密码"
            required
          >
        </div>
        <div class="form-group">
          <label>确认密码</label>
          <input 
            v-model="registerForm.confirmPassword" 
            type="password" 
            class="form-control" 
            placeholder="请再次输入密码"
            required
          >
        </div>
        <div class="form-group">
          <label>真实姓名</label>
          <input 
            v-model="registerForm.realName" 
            type="text" 
            class="form-control" 
            placeholder="请输入真实姓名"
          >
        </div>
        <div class="form-group">
          <label>邮箱</label>
          <input 
            v-model="registerForm.email" 
            type="email" 
            class="form-control" 
            placeholder="请输入邮箱"
          >
        </div>
        <button type="submit" class="btn btn-success btn-block">注 册</button>
        <p class="switch-text">
          已有账号？<a href="#" @click.prevent="toggleMode">立即登录</a>
        </p>
      </form>
    </div>
  </div>
</template>

<script setup>
/**
 * 登录/注册页面逻辑
 * 
 * 使用Vue 3的Composition API（组合式API）
 * - ref: 创建响应式基本类型数据
 * - reactive: 创建响应式对象
 * - useRouter: Vue Router提供的路由实例
 */
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { login, register } from '@/api/drone'

// 获取路由实例，用于页面跳转
const router = useRouter()

// 是否为注册模式（false=登录，true=注册）
const isRegister = ref(false)

// 登录表单数据（响应式对象）
const loginForm = reactive({
  username: '',  // 用户名
  password: ''   // 密码
})

// 注册表单数据（响应式对象）
const registerForm = reactive({
  username: '',          // 用户名
  password: '',          // 密码
  confirmPassword: '',   // 确认密码
  realName: '',          // 真实姓名
  email: ''              // 邮箱
})

/**
 * 切换登录/注册模式
 * 点击“立即注册”或“立即登录”链接时触发
 */
const toggleMode = () => {
  isRegister.value = !isRegister.value  // 取反切换
}

/**
 * 处理登录
 * async/await 处理异步请求
 */
const handleLogin = async () => {
  try {
    // 调用登录API
    const res = await login(loginForm)
    
    // 检查响应状态码
    if (res.code === 200) {
      // 登录成功，保存Token和用户名到localStorage
      localStorage.setItem('token', res.data.token)
      localStorage.setItem('username', res.data.username)
      
      alert('登录成功！')
      // 跳转到无人机管理页面
      router.push('/drones')
    } else {
      // 登录失败，显示错误消息
      alert(res.message || '登录失败')
    }
  } catch (error) {
    // 捕获网络错误或其他异常
    console.error('登录错误:', error)
    alert('登录失败，请检查网络连接')
  }
}

/**
 * 处理注册
 */
const handleRegister = async () => {
  // 验证两次输入的密码是否一致
  if (registerForm.password !== registerForm.confirmPassword) {
    alert('两次输入的密码不一致')
    return  // 终止函数执行
  }
  
  try {
    // 调用注册API
    const res = await register(registerForm)
    
    if (res.code === 200) {
      alert('注册成功！请登录')
      // 切换到登录模式
      isRegister.value = false
      // 清空注册表单（使用Object.assign批量赋值）
      Object.assign(registerForm, {
        username: '',
        password: '',
        confirmPassword: '',
        realName: '',
        email: ''
      })
    } else {
      alert(res.message || '注册失败')
    }
  } catch (error) {
    console.error('注册错误:', error)
    alert('注册失败，请检查网络连接')
  }
}
</script>

<style scoped>
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.login-box {
  background: white;
  padding: 40px;
  border-radius: 10px;
  box-shadow: 0 10px 25px rgba(0, 0, 0, 0.2);
  width: 100%;
  max-width: 450px;
}

.login-title {
  text-align: center;
  margin-bottom: 30px;
  color: #333;
  font-size: 24px;
}

.form-group {
  margin-bottom: 20px;
}

.form-group label {
  display: block;
  margin-bottom: 5px;
  color: #555;
  font-weight: 500;
}

.form-control {
  width: 100%;
  padding: 10px 15px;
  border: 1px solid #ddd;
  border-radius: 5px;
  font-size: 14px;
  transition: border-color 0.3s;
}

.form-control:focus {
  outline: none;
  border-color: #667eea;
}

.btn {
  padding: 12px;
  border: none;
  border-radius: 5px;
  font-size: 16px;
  cursor: pointer;
  transition: all 0.3s;
}

.btn-primary {
  background: #667eea;
  color: white;
}

.btn-primary:hover {
  background: #5568d3;
}

.btn-success {
  background: #48bb78;
  color: white;
}

.btn-success:hover {
  background: #38a169;
}

.btn-block {
  width: 100%;
  margin-top: 10px;
}

.switch-text {
  text-align: center;
  margin-top: 20px;
  color: #666;
}

.switch-text a {
  color: #667eea;
  text-decoration: none;
  font-weight: 500;
}

.switch-text a:hover {
  text-decoration: underline;
}
</style>
