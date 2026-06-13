// 导入封装好的axios实例（在request.js中定义）
import request from '@/utils/request'

/**
 * API接口封装层
 * 
 * 作用：
 * 1. 统一管理所有后端接口
 * 2. 封装HTTP请求细节
 * 3. 提供语义化的函数名
 * 
 * 所有函数都返回Promise，可以使用async/await调用
 */

/**
 * 用户登录
 * @param {Object} data - 登录表单数据 { username, password }
 * @returns {Promise} 返回Promise，解析后得到响应结果
 * 
 * 使用示例：
 * const res = await login({ username: 'admin', password: '123456' })
 */
export function login(data) {
  return request({
    url: '/auth/login',  // 完整URL: /api/v1/auth/login
    method: 'post',      // HTTP POST方法
    data                 // 请求体数据（JSON格式）
  })
}

/**
 * 用户注册
 * @param {Object} data - 注册表单数据 { username, password, realName, email }
 * @returns {Promise}
 */
export function register(data) {
  return request({
    url: '/auth/register',
    method: 'post',
    data
  })
}

/**
 * 获取无人机列表（支持分页和多条件查询）
 * @param {Object} params - 查询参数 { model, serialNumber, status, current, size }
 * @returns {Promise}
 * 
 * 使用示例：
 * const res = await getDroneList({ model: 'Mavic', current: 1, size: 10 })
 */
export function getDroneList(params) {
  return request({
    url: '/drones',       // 完整URL: /api/v1/drones
    method: 'get',        // HTTP GET方法
    params                // 查询参数（会拼接到URL后面）
  })
}

/**
 * 获取单个无人机详情
 * @param {Number} id - 无人机ID
 * @returns {Promise}
 * 
 * 使用示例：
 * const res = await getDroneById(1)
 */
export function getDroneById(id) {
  return request({
    url: `/drones/${id}`,  // 模板字符串，拼接ID到URL
    method: 'get'
  })
}

/**
 * 新增无人机
 * @param {Object} data - 无人机数据 { model, serialNumber, manufacturer, ... }
 * @returns {Promise}
 * 
 * 使用示例：
 * const res = await addDrone({ model: 'DJI Mavic 3', serialNumber: 'SN123456' })
 */
export function addDrone(data) {
  return request({
    url: '/drones',
    method: 'post',
    data  // 请求体数据
  })
}

/**
 * 更新无人机信息
 * @param {Number} id - 无人机ID
 * @param {Object} data - 更新后的数据
 * @returns {Promise}
 * 
 * 使用示例：
 * const res = await updateDrone(1, { model: 'DJI Mavic 3 Pro', status: '正常' })
 */
export function updateDrone(id, data) {
  return request({
    url: `/drones/${id}`,  // URL中包含ID
    method: 'put',         // HTTP PUT方法（更新）
    data
  })
}

/**
 * 删除无人机（逻辑删除）
 * @param {Number} id - 无人机ID
 * @returns {Promise}
 * 
 * 使用示例：
 * const res = await deleteDrone(1)
 */
export function deleteDrone(id) {
  return request({
    url: `/drones/${id}`,
    method: 'delete'  // HTTP DELETE方法
  })
}
