# 无人机信息管理系统 - 快速启动指南

## 🚀 5分钟快速启动

### 前置要求

请确保您的系统已安装以下软件：

1. **JDK 8+** 
   - 下载地址: https://www.oracle.com/java/technologies/javase/javase8-archive-downloads.html
   - 验证: `java -version`

2. **Maven 3.x**
   - 下载地址: https://maven.apache.org/download.cgi
   - 验证: `mvn -version`

3. **Node.js 14+**
   - 下载地址: https://nodejs.org/
   - 验证: `node --version` 和 `npm --version`

---

## 方式一：使用启动脚本（推荐）

### Windows PowerShell

```powershell
# 在项目根目录执行
.\start-drone-system.ps1
```

脚本会自动完成：
- ✅ 检查Java和Node.js环境
- ✅ 编译后端项目
- ✅ 启动后端服务（端口8080）
- ✅ 安装前端依赖
- ✅ 启动前端服务（端口3000）

---

## 方式二：手动启动

### 步骤1：启动后端

```bash
# 进入后端目录
cd baseplatform

# 编译项目
mvn clean package -DskipTests

# 运行
java -jar target\basePlatform-0.0.1-SNAPSHOT.jar
```

**验证后端启动成功**：
- 控制台输出："无人机信息管理系统启动成功！"
- 访问: http://localhost:8080

### 步骤2：启动前端

打开新的终端窗口：

```bash
# 进入前端目录
cd frontend

# 安装依赖（首次运行需要）
npm install

# 启动开发服务器
npm run dev
```

**验证前端启动成功**：
- 控制台输出本地访问地址
- 浏览器访问: http://localhost:3000

---

## 数据库配置

### 默认配置（SQLite）

系统默认使用SQLite数据库，无需额外配置。首次启动时会自动创建 `data/drone.db` 文件。

**优点**：
- 零配置
- 无需安装数据库服务器
- 适合开发和测试

**缺点**：
- 性能不如MySQL
- 不适合生产环境

### 切换到MySQL

如果您想使用MySQL数据库：

#### 1. 安装MySQL

- 下载地址: https://dev.mysql.com/downloads/mysql/
- 或使用Docker: `docker run --name mysql -e MYSQL_ROOT_PASSWORD=root -p 3306:3306 -d mysql:8.0`

#### 2. 创建数据库

```sql
CREATE DATABASE drone_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

#### 3. 修改配置文件

编辑 `baseplatform/src/main/resources/application.yml`:

```yaml
spring:
  profiles:
    active: mysql  # 改为mysql
```

编辑 `baseplatform/src/main/resources/application-mysql.yml`:

```yaml
spring:
  datasource:
    username: root      # 修改为您的用户名
    password: root      # 修改为您的密码
```

#### 4. 重启后端服务

```bash
cd baseplatform
mvn clean spring-boot:run
```

---

## 常见问题

### Q1: 端口被占用怎么办？

**后端端口8080被占用**:

编辑 `baseplatform/src/main/resources/application.yml`:
```yaml
server:
  port: 8081  # 改为其他端口
```

**前端端口3000被占用**:

编辑 `frontend/vite.config.js`:
```javascript
server: {
  port: 3001,  // 改为其他端口
}
```

### Q2: Maven下载依赖很慢？

配置国内镜像源，编辑 `~/.m2/settings.xml`:

```xml
<mirrors>
  <mirror>
    <id>aliyun</id>
    <mirrorOf>*</mirrorOf>
    <url>https://maven.aliyun.com/repository/public</url>
  </mirror>
</mirrors>
```

### Q3: npm安装依赖失败？

配置淘宝镜像：

```bash
npm config set registry https://registry.npmmirror.com
```

然后重新安装：

```bash
cd frontend
rm -rf node_modules
npm install
```

### Q4: 前端无法连接后端？

检查以下几点：

1. 后端是否正常启动（访问 http://localhost:8080）
2. 前端代理配置是否正确（查看 `frontend/vite.config.js`）
3. 浏览器控制台是否有CORS错误
4. 防火墙是否阻止了连接

### Q5: 数据库表没有自动创建？

检查日志中是否有SQL执行错误。如果问题依然存在：

1. 手动执行 `baseplatform/src/main/resources/db/schema.sql`
2. 检查数据库连接配置是否正确
3. 确认数据库用户有创建表的权限

---

## 测试系统功能

启动成功后，在浏览器中访问 http://localhost:3000

### 测试清单

- [ ] 页面正常加载，显示"无人机信息管理系统"标题
- [ ] 点击"新增"按钮，弹出表单
- [ ] 填写无人机信息并保存
- [ ] 列表中显示新增的无人机
- [ ] 点击"编辑"按钮，可以修改信息
- [ ] 点击"删除"按钮，可以删除记录
- [ ] 使用搜索框进行条件查询
- [ ] 分页功能正常工作

---

## 下一步

系统启动成功后，您可以：

1. 📖 阅读 [完整文档](DRONE_README.md) 了解系统架构
2. 🔧 根据业务需求定制功能
3. 🧪 编写单元测试提高代码质量
4. 📊 添加数据统计和报表功能
5. 🔐 实现用户认证和权限管理

---

## 技术支持

如遇到问题：

1. 查看控制台日志
2. 检查 [常见问题](#常见问题) 部分
3. 查阅 [API文档](harness-collab/04-api-docs/drone-api.md)
4. 提交Issue或联系开发者

---

**祝您使用愉快！** 🎉
