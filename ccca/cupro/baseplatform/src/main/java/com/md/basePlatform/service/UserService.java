package com.md.basePlatform.service;

import com.md.basePlatform.domain.User;

/**
 * 用户服务接口 - 定义用户相关的业务逻辑
 * 
 * 职责：
 * 1. 用户注册
 * 2. 用户登录
 * 3. 用户查询
 * 
 * 接口的好处：
 * - 定义规范，便于多人协作
 * - 可以轻松切换不同的实现类
 * - 便于单元测试（可以Mock）
 */
public interface UserService {
    
    /**
     * 用户注册
     * 
     * 业务流程：
     * 1. 检查用户名是否已存在
     * 2. 对密码进行加密
     * 3. 设置默认状态为正常
     * 4. 设置创建时间
     * 5. 插入数据库
     * 
     * @param user 用户对象，包含注册信息（username, password, realName, email等）
     * @return 新创建的用户ID
     * @throws BusinessException 如果用户名已存在或注册失败
     */
    Long register(User user);
    
    /**
     * 用户登录
     * 
     * 业务流程：
     * 1. 根据用户名查询用户
     * 2. 验证用户是否存在
     * 3. 验证密码是否正确
     * 4. 检查账号状态是否正常
     * 5. 清除密码字段（不返回给前端）
     * 6. 返回用户信息
     * 
     * @param username 用户名
     * @param password 密码（明文，会在Service层加密后比对）
     * @return 用户信息（不包含密码）
     * @throws BusinessException 如果用户名或密码错误，或账号被禁用
     */
    User login(String username, String password);
    
    /**
     * 根据用户名查询用户
     * 
     * @param username 用户名
     * @return 用户对象，如果不存在返回null
     */
    User findByUsername(String username);
}
