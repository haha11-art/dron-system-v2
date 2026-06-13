// 导入axios库（HTTP客户端）
import axios from 'axios'

/**
 * HTTP请求工具 - 基于axios封装
 * 
 * 主要功能：
 * 1. 统一配置基础URL和超时时间
 * 2. 请求拦截器：自动添加Token
 * 3. 响应拦截器：统一处理错误
 * 4. 简化API调用方式
 */

// 创建axios实例，配置默认参数
const request = axios.create({
  baseURL: '/api/v1',   // 基础URL，所有请求都会自动加上这个前缀
  timeout: 10000        // 超时时间：10秒，超过这个时间请求会被自动取消
})

/**
 * 请求拦截器 - 在发送请求之前执行
 * 
 * 作用：
 * 1. 统一添加认证Token
 * 2. 记录请求日志
 * 3. 可以对请求数据进行统一处理
 */
request.interceptors.request.use(
  config => {
    // 从localStorage获取Token（登录时保存的）
    const token = localStorage.getItem('token')
    if (token) {
      // 将Token添加到请求头Authorization字段
      // Bearer 是JWT Token的标准前缀
      config.headers['Authorization'] = `Bearer ${token}`
    }
    
    // 打印请求日志，方便调试
    console.log('发送请求:', config.method.toUpperCase(), config.url)
    
    // 必须返回config，否则请求会被阻断
    return config
  },
  error => {
    // 请求发生错误时的处理
    console.error('请求错误:', error)
    return Promise.reject(error)  // 将错误传递给调用者
  }
)

/**
 * 响应拦截器 - 在收到响应之后执行
 * 
 * 作用：
 * 1. 统一处理业务错误（code !== 200）
 * 2. 统一处理网络错误
 * 3. 简化响应数据结构
 */
request.interceptors.response.use(
  response => {
    // 获取后端返回的数据
    const res = response.data
    
    // 检查业务状态码
    if (res.code !== 200) {
      // 如果不是200，说明业务逻辑出错
      console.error('响应错误:', res.message)
      alert(res.message || '请求失败')  // 弹出错误提示
      return Promise.reject(new Error(res.message || '请求失败'))  // 抛出错误
    }
    
    // 返回响应数据（而不是整个response对象）
    // 这样调用方可以直接使用 res.data
    return res
  },
  error => {
    // 网络错误或服务器错误的处理
    console.error('响应错误:', error.message)
    alert('网络错误: ' + error.message)  // 弹出网络错误提示
    return Promise.reject(error)
  }
)

// 导出配置好的axios实例
export default request
