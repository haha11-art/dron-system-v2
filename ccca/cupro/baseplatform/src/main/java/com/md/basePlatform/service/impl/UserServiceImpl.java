package com.md.basePlatform.service.impl;

import com.md.basePlatform.domain.User;
import com.md.basePlatform.exception.BusinessException;
import com.md.basePlatform.repository.UserMapper;
import com.md.basePlatform.service.UserService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * 用户服务实现类 - 实现用户相关的业务逻辑
 * 
 * 职责：
 * 1. 用户注册（检查重复、密码加密、数据验证）
 * 2. 用户登录（验证用户名密码、检查账号状态）
 * 3. 密码加密（MD5，生产环境应使用BCrypt）
 * 
 * @Service 注解让Spring自动扫描并管理这个Bean
 */
@Service  // 标识为服务层组件
public class UserServiceImpl implements UserService {
    
    @Resource  // 注入UserMapper，用于数据库操作
    private UserMapper userMapper;
    
    /**
     * 用户注册
     * 
     * 业务流程：
     * 1. 检查用户名是否已存在（防止重复注册）
     * 2. 对密码进行MD5加密（安全存储）
     * 3. 设置默认状态为1（正常）
     * 4. 设置创建时间和更新时间
     * 5. 插入数据库
     * 6. 返回新生成的用户ID
     * 
     * @param user 用户对象，包含注册信息
     * @return 新创建的用户ID
     * @throws BusinessException 如果用户名已存在或注册失败
     */
    @Override
    public Long register(User user) {
        // 1. 检查用户名是否已存在
        User existUser = userMapper.findByUsername(user.getUsername());
        if (existUser != null) {
            throw new BusinessException("用户名已存在");  // 抛出异常，终止注册
        }
        
        // 2. 对密码进行加密（简单MD5，实际项目应使用BCrypt）
        user.setPassword(encryptPassword(user.getPassword()));
        
        // 3. 设置默认状态：1表示正常，0表示禁用
        user.setStatus(1);
        
        // 4. 设置时间戳
        user.setCreateTime(java.time.LocalDateTime.now().toString());
        user.setUpdateTime(java.time.LocalDateTime.now().toString());
        
        // 5. 插入数据库
        int result = userMapper.insert(user);
        if (result <= 0) {
            throw new BusinessException("注册失败");
        }
        
        // 6. 返回新生成的用户ID（MyBatis会自动回填ID）
        return user.getId();
    }
    
    /**
     * 用户登录
     * 
     * 业务流程：
     * 1. 根据用户名查询用户
     * 2. 验证用户是否存在
     * 3. 验证密码是否正确（加密后比对）
     * 4. 检查账号状态是否正常
     * 5. 清除密码字段（安全考虑，不返回给前端）
     * 6. 返回用户信息
     * 
     * @param username 用户名
     * @param password 密码（明文）
     * @return 用户信息（密码字段为null）
     * @throws BusinessException 如果用户名或密码错误，或账号被禁用
     */
    @Override
    public User login(String username, String password) {
        // 1. 根据用户名查询用户
        User user = userMapper.findByUsername(username);
        if (user == null) {
            // 不提示“用户名不存在”，避免被恶意探测
            throw new BusinessException("用户名或密码错误");
        }
        
        // 2. 验证密码（将前端传来的密码加密后与数据库比对）
        if (!user.getPassword().equals(encryptPassword(password))) {
            throw new BusinessException("用户名或密码错误");
        }
        
        // 3. 检查账号状态
        if (user.getStatus() == 0) {
            throw new BusinessException("账号已被禁用");
        }
        
        // 4. 清除密码字段，不返回给前端（安全考虑）
        user.setPassword(null);
        return user;
    }
    
    /**
     * 根据用户名查询用户
     * 
     * @param username 用户名
     * @return 用户对象，如果不存在返回null
     */
    @Override
    public User findByUsername(String username) {
        return userMapper.findByUsername(username);
    }
    
    /**
     * 密码加密方法（MD5）
     * 
     * 加密流程：
     * 1. 获取MD5算法实例
     * 2. 将密码字符串转换为字节数组
     * 3. 计算MD5哈希值
     * 4. 将字节数组转换为16进制字符串
     * 
     * 示例：
     * 输入："123456"
     * 输出："e10adc3949ba59abbe56e057f20f883e"
     * 
     * 注意：
     * - MD5是单向加密，不可逆
     * - 相同密码加密后结果相同
     * - 生产环境应使用BCrypt（带盐值，更安全）
     * 
     * @param password 明文密码
     * @return 加密后的密码字符串（32位16进制）
     */
    private String encryptPassword(String password) {
        try {
            // 获取MD5算法实例
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("MD5");
            // 计算哈希值
            byte[] array = md.digest(password.getBytes());
            // 转换为16进制字符串
            StringBuilder sb = new StringBuilder();
            for (byte b : array) {
                // %02x 表示两位16进制数，不足补0
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException("密码加密失败", e);
        }
    }
}
