package com.md.basePlatform.controller;

import com.md.basePlatform.common.Result;
import com.md.basePlatform.domain.User;
import com.md.basePlatform.service.UserService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * 认证控制器 - 处理用户登录和注册
 * 
 * 职责：
 * 1. 接收用户登录请求，验证用户名密码
 * 2. 接收用户注册请求，创建新用户
 * 3. 生成和管理Token（简化版，生产环境应使用JWT）
 * 
 * URL路径：/api/v1/auth
 */
@RestController  // REST控制器，返回JSON数据
@RequestMapping("/api/v1/auth")  // 统一URL前缀
public class AuthController {
    
    @Resource  // 注入用户服务层
    private UserService userService;
    
    /**
     * 用户登录接口
     * 
     * HTTP方法：POST
     * URL：/api/v1/auth/login
     * 请求体：{ username: "admin", password: "123456" }
     * 响应：{ code: 200, message: "登录成功", data: { token: "...", user: {...} } }
     * 
     * 业务流程：
     * 1. 接收前端传来的用户名和密码
     * 2. 调用Service层验证用户名密码
     * 3. 验证成功后生成Token
     * 4. 返回Token和用户信息（不包含密码）
     * 
     * @param request 登录请求对象，包含用户名和密码
     * @return 登录结果，包含Token和用户信息
     */
    @PostMapping("/login")  // 映射POST请求到/login路径
    public Result<Map<String, Object>> login(@RequestBody LoginRequest request) {
        // 调用Service层进行登录验证
        User user = userService.login(request.getUsername(), request.getPassword());
        
        // 生成Token（简化实现，实际项目应使用JWT）
        String token = generateToken(user.getUsername());
        
        // 构建响应数据
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);      // Token用于后续请求的认证
        data.put("user", user);        // 用户信息（密码已被清除）
        
        return Result.success("登录成功", data);
    }
    
    /**
     * 用户注册接口
     * 
     * HTTP方法：POST
     * URL：/api/v1/auth/register
     * 请求体：{ username: "admin", password: "123456", realName: "张三", email: "xxx@example.com" }
     * 响应：{ code: 200, message: "注册成功", data: 1 }
     * 
     * 业务流程：
     * 1. 接收前端传来的用户信息
     * 2. 检查用户名是否已存在
     * 3. 对密码进行加密
     * 4. 插入数据库
     * 5. 返回新用户的ID
     * 
     * @param user 用户对象，包含注册信息
     * @return 新创建的用户ID
     */
    @PostMapping("/register")  // 映射POST请求到/register路径
    public Result<Long> register(@RequestBody User user) {
        Long id = userService.register(user);  // 调用Service层执行注册
        return Result.success("注册成功", id);
    }
    
    /**
     * 生成Token（简化实现）
     * 
     * Token格式：Bearer + UUID + _ + 用户名
     * 例如：Bearer a1b2c3d4e5f6..._admin
     * 
     * 注意：这是简化实现，生产环境应该使用JWT（JSON Web Token）
     * JWT的优势：
     * - 可以携带更多信息（用户ID、角色等）
     * - 有过期时间控制
     * - 防篡改（签名机制）
     * 
     * @param username 用户名
     * @return 生成的Token字符串
     */
    private String generateToken(String username) {
        // 使用UUID生成随机字符串，确保唯一性
        return "Bearer " + UUID.randomUUID().toString().replace("-", "") + "_" + username;
    }
    
    /**
     * 登录请求DTO（Data Transfer Object）
     * 
     * DTO的作用：
     * 1. 专门用于接收前端传来的登录数据
     * 2. 只包含登录需要的字段（用户名和密码）
     * 3. 与User实体分离，避免暴露不必要的字段
     * 
     * 为什么不用User对象？
     * - User包含很多字段（id、realName、email等），但登录只需要username和password
     * - 使用DTO更清晰，符合单一职责原则
     */
    static class LoginRequest {
        private String username;  // 用户名
        private String password;  // 密码
        
        // Getter和Setter方法
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
}
