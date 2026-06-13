package com.md.basePlatform.repository;

import com.md.basePlatform.domain.User;
import org.apache.ibatis.annotations.*;

/**
 * 用户Mapper接口 - 数据访问层（DAO）
 * 
 * 职责：
 * 1. 定义用户数据的数据库操作方法
 * 2. MyBatis自动生成实现类
 * 3. 执行SQL语句，完成CRUD操作
 * 
 * @Mapper 注解让MyBatis扫描这个接口并创建代理对象
 */
@Mapper  // MyBatis Mapper接口
public interface UserMapper {
    
    /**
     * 根据用户名查询用户
     * 
     * SQL说明：
     * - SELECT *: 查询所有字段
     * - WHERE username = #{username}: 按用户名精确查询
     * - #{username}: 预编译占位符，防止SQL注入
     * 
     * 使用场景：
     * 1. 登录时验证用户名是否存在
     * 2. 注册时检查用户名是否重复
     * 
     * @param username 用户名
     * @return 用户对象，如果不存在返回null
     */
    @Select("SELECT * FROM sys_user WHERE username = #{username}")
    User findByUsername(String username);
    
    /**
     * 插入新用户
     * 
     * SQL说明：
     * - INSERT INTO: 插入数据到sys_user表
     * - VALUES: 对应字段的值
     * - #{property}: MyBatis占位符，自动从User对象获取值
     * - @Options(useGeneratedKeys=true): 返回数据库生成的自增ID
     * - keyProperty="id": 将生成的ID赋值给user对象的id属性
     * 
     * @param user 要插入的用户对象
     * @return 影响的行数（成功为1，失败为0）
     */
    @Insert("INSERT INTO sys_user(username, password, real_name, email, phone, status, create_time, update_time) " +
            "VALUES(#{username}, #{password}, #{realName}, #{email}, #{phone}, #{status}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")  // 返回自增主键
    int insert(User user);
    
    /**
     * 根据ID查询用户
     * 
     * SQL说明：
     * - SELECT *: 查询所有字段
     * - WHERE id = #{id}: 按ID精确查询
     * 
     * 使用场景：
     * 1. 根据ID获取用户详细信息
     * 2. 验证用户是否存在
     * 
     * @param id 用户ID
     * @return 用户对象，如果不存在返回null
     */
    @Select("SELECT * FROM sys_user WHERE id = #{id}")
    User findById(Long id);
}
