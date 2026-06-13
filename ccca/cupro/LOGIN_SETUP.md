# 登录和注册功能安装指南

## 📦 已完成的工作

### 后端部分 ✅
1. ✅ 创建用户实体类 `User.java`
2. ✅ 创建用户 Mapper `UserMapper.java`
3. ✅ 创建用户服务 `UserService.java` 和 `UserServiceImpl.java`
4. ✅ 创建认证控制器 `AuthController.java`
5. ✅ 更新数据库脚本，添加用户表 `sys_user`
6. ✅ 更新 Shiro 配置，允许认证接口匿名访问

### 前端部分 ✅
1. ✅ 创建登录页面 `Login.vue`（包含登录和注册功能）
2. ✅ 创建路由配置 `router/index.js`
3. ✅ 更新 `main.js` 以使用路由
4. ✅ 更新 `App.vue` 以使用路由视图
5. ✅ 更新 `DroneManagement.vue`，添加用户信息显示和登出功能
6. ✅ 在 `drone.js` 中添加登录和注册 API

---

## 🔧 需要执行的步骤

### 步骤1：重启后端

在后端终端中按 `Ctrl+C` 停止当前运行，然后重新启动：

```powershell
cd D:\ccca\cupro\baseplatform
mvn spring-boot:run
```

启动成功后，您会看到：
```
====================================
无人机信息管理系统启动成功！
访问地址: http://localhost:8080
====================================
```

**注意**：首次启动时会创建用户表 `sys_user`。

---

### 步骤2：安装 Vue Router

在前端项目中安装 Vue Router 依赖：

```powershell
cd D:\ccca\cupro\frontend
npm install vue-router@4
```

等待安装完成。

---

### 步骤3：重启前端

如果前端正在运行，先按 `Ctrl+C` 停止，然后重新启动：

```powershell
npm run dev
```

启动成功后，浏览器会自动打开或手动访问：
```
http://localhost:3000
```

---

## 🎯 功能测试

### 1. 测试注册功能

1. 访问 `http://localhost:3000`，会自动跳转到登录页面
2. 点击"立即注册"链接
3. 填写注册表单：
   - 用户名：admin
   - 密码：123456
   - 确认密码：123456
   - 真实姓名：管理员
   - 邮箱：admin@example.com
4. 点击"注 册"按钮
5. 提示"注册成功！请登录"

### 2. 测试登录功能

1. 使用刚注册的账号登录：
   - 用户名：admin
   - 密码：123456
2. 点击"登 录"按钮
3. 登录成功后跳转到无人机管理页面
4. 右上角显示"欢迎，admin"

### 3. 测试登出功能

1. 点击右上角的"登出"按钮
2. 系统会清除 Token 并跳转回登录页面

---

## 🔐 安全说明

### 当前实现（开发阶段）

- ✅ 密码简单加密（MD5）
- ✅ 简单的 Token 生成（UUID）
- ✅ 路由守卫保护需要认证的页面
- ✅ Token 存储在 localStorage

### 生产环境建议

如果需要部署到生产环境，建议：

1. **使用 BCrypt 加密密码**
   ```java
   // 替换 UserServiceImpl 中的 encryptPassword 方法
   import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
   ```

2. **使用 JWT Token**
   ```xml
   <!-- 在 pom.xml 中添加 -->
   <dependency>
       <groupId>io.jsonwebtoken</groupId>
       <artifactId>jjwt</artifactId>
       <version>0.9.1</version>
   </dependency>
   ```

3. **Token 过期时间**
   - Access Token: 30分钟
   - Refresh Token: 7天

4. **HTTPS 传输**
   - 所有 API 请求必须使用 HTTPS

---

## 📊 数据库变更

新增了 `sys_user` 表，结构如下：

```sql
CREATE TABLE IF NOT EXISTS sys_user (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    real_name VARCHAR(50),
    email VARCHAR(100),
    phone VARCHAR(20),
    status TINYINT DEFAULT 1,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP
);
```

---

## 🐛 常见问题

### 问题1：前端报错 "vue-router not found"

**原因**：Vue Router 未安装

**解决**：
```powershell
cd D:\ccca\cupro\frontend
npm install vue-router@4
```

### 问题2：后端启动失败，提示用户表已存在

**原因**：数据库脚本重复执行

**解决**：删除旧的数据库文件，重新启动
```powershell
cd D:\ccca\cupro\baseplatform
Remove-Item data\drone.db
mvn spring-boot:run
```

### 问题3：登录后无法访问无人机管理页面

**原因**：Token 未正确保存或路由守卫问题

**检查**：
1. 打开浏览器开发者工具（F12）
2. 查看 Application → Local Storage
3. 确认有 `token` 和 `username` 两个键值
4. 如果没有，检查登录 API 返回的数据格式

### 问题4：注册时提示"用户名已存在"

**原因**：该用户名已被注册

**解决**：使用不同的用户名，或删除数据库中的现有用户

---

## 📝 API 接口说明

### 用户注册

**请求**：
```
POST http://localhost:8080/api/v1/auth/register
Content-Type: application/json

{
  "username": "admin",
  "password": "123456",
  "realName": "管理员",
  "email": "admin@example.com",
  "phone": "13800138000"
}
```

**响应**：
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "userId": 1
  }
}
```

### 用户登录

**请求**：
```
POST http://localhost:8080/api/v1/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "123456"
}
```

**响应**：
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "token": "a1b2c3d4-e5f6-...",
    "username": "admin",
    "realName": "管理员"
  }
}
```

---

## 🎉 完成！

完成以上步骤后，您的系统将拥有完整的登录和注册功能：

✅ 用户可以注册新账号  
✅ 用户可以使用账号密码登录  
✅ 登录后可以访问无人机管理功能  
✅ 右上角显示当前登录用户  
✅ 可以点击登出按钮退出登录  
✅ 未登录用户会被自动重定向到登录页面  

如有任何问题，请随时告诉我！😊
