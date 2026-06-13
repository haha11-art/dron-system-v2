package com.md.basePlatform.domain;

import java.io.Serializable;

/**
 * 用户实体类 - 对应数据库sys_user表
 * 
 * 作用：
 * 1. 映射数据库表结构
 * 2. 在层之间传输数据
 * 3. 实现Serializable接口，支持序列化（可用于Session、缓存等）
 * 
 * 数据库表结构：
 * CREATE TABLE sys_user (
 *   id INTEGER PRIMARY KEY AUTOINCREMENT,
 *   username TEXT NOT NULL UNIQUE,
 *   password TEXT NOT NULL,
 *   real_name TEXT,
 *   email TEXT,
 *   phone TEXT,
 *   status INTEGER DEFAULT 1,
 *   create_time TEXT,
 *   update_time TEXT
 * );
 */
public class User implements Serializable {
    
    private static final long serialVersionUID = 1L;  // 序列化版本号
    
    /**
     * 用户ID（主键，自增）
     */
    private Long id;
    
    /**
     * 用户名（唯一，不能重复）
     */
    private String username;
    
    /**
     * 密码（MD5加密后存储）
     * 注意：返回给前端时会设置为null，避免泄露
     */
    private String password;
    
    /**
     * 真实姓名
     */
    private String realName;
    
    /**
     * 邮箱地址
     */
    private String email;
    
    /**
     * 手机号码
     */
    private String phone;
    
    /**
     * 账号状态
     * 0 - 禁用（无法登录）
     * 1 - 正常（可以登录）
     */
    private Integer status;
    
    /**
     * 创建时间（格式：yyyy-MM-dd HH:mm:ss）
     */
    private String createTime;
    
    /**
     * 更新时间（格式：yyyy-MM-dd HH:mm:ss）
     */
    private String updateTime;
    
    // ==================== Getter和Setter方法 ====================
    // 这些方法用于访问和修改私有字段，符合JavaBean规范
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public String getRealName() { return realName; }
    public void setRealName(String realName) { this.realName = realName; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    
    public String getCreateTime() { return createTime; }
    public void setCreateTime(String createTime) { this.createTime = createTime; }
    
    public String getUpdateTime() { return updateTime; }
    public void setUpdateTime(String updateTime) { this.updateTime = updateTime; }
}
