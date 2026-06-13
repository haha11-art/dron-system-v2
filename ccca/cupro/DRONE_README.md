# 无人机信息管理系统

## 项目简介

这是一个基于Spring Boot 2.2.x和Vue 3的无人机信息管理系统，实现了无人机的增删改查功能。系统采用前后端分离架构，支持SQLite和MySQL数据库自由切换。

## 技术栈

### 后端
- Spring Boot 2.2.13.RELEASE
- MyBatis 3.5.x
- Apache Shiro 1.7.1
- Alibaba Druid 1.2.8
- SQLite / MySQL
- Lombok

### 前端
- Vue 3.3.4
- Bootstrap 4.6.2
- Axios 1.6.0
- Vite 4.4.9

## 项目结构

```
cupro/
├── baseplatform/              # Spring Boot后端
│   ├── src/main/java/com/md/basePlatform/
│   │   ├── config/           # 配置类
│   │   ├── common/           # 公共类
│   │   ├── exception/        # 异常处理
│   │   ├── interceptor/      # 拦截器
│   │   ├── controller/       # 控制器层
│   │   ├── service/          # 服务层（接口+实现）
│   │   ├── repository/       # 数据访问层
│   │   └── domain/           # 领域层
│   └── src/main/resources/
│       ├── mapper/           # MyBatis XML映射
│       ├── db/               # 数据库脚本
│       └── application*.yml  # 配置文件
└── frontend/                 # Vue 3前端
    ├── src/
    │   ├── api/             # API调用模块
    │   ├── views/           # 页面组件
    │   ├── utils/           # 工具类
    │   └── App.vue
    ├── package.json
    └── vite.config.js
```

## 快速开始

### 环境要求

- JDK 8+
- Node.js 14+
- Maven 3.x

### 后端启动

```bash
# 进入后端目录
cd baseplatform

# 使用Maven编译运行
mvn clean spring-boot:run

# 或者打包后运行
mvn clean package
java -jar target/basePlatform-0.0.1-SNAPSHOT.jar
```

后端默认运行在 http://localhost:8080

### 前端启动

```bash
# 进入前端目录
cd frontend

# 安装依赖
npm install

# 开发模式运行
npm run dev

# 生产构建
npm run build
```

前端默认运行在 http://localhost:3000

### 数据库切换

#### 使用SQLite（默认）

无需额外配置，系统会自动创建 `data/drone.db` 文件。

#### 切换到MySQL

1. 修改 `baseplatform/src/main/resources/application.yml`:
```yaml
spring:
  profiles:
    active: mysql
```

2. 修改 `baseplatform/src/main/resources/application-mysql.yml`:
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/drone_db?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
    username: your_username
    password: your_password
```

3. 手动创建数据库：
```sql
CREATE DATABASE drone_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

## API文档

### 无人机管理API

| 方法 | 路径 | 说明 |
|------|------|------|
| GET | /api/v1/drones | 分页查询无人机列表 |
| GET | /api/v1/drones/{id} | 获取单个无人机详情 |
| POST | /api/v1/drones | 新增无人机 |
| PUT | /api/v1/drones/{id} | 更新无人机信息 |
| DELETE | /api/v1/drones/{id} | 删除无人机 |

### 请求示例

**查询无人机列表**
```
GET /api/v1/drones?current=1&size=10&model=Mavic&status=正常
```

**新增无人机**
```json
POST /api/v1/drones
{
  "model": "DJI Mavic 3",
  "serialNumber": "SN123456789",
  "manufacturer": "DJI",
  "purchaseDate": "2024-01-15",
  "purchasePrice": 12999.00,
  "maxFlightTime": 46,
  "maxFlightDistance": 15000,
  "status": "正常",
  "storageLocation": "仓库A",
  "responsiblePerson": "张三"
}
```

### 响应格式

**成功响应**
```json
{
  "code": 200,
  "message": "success",
  "data": {}
}
```

**分页响应**
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "total": 100,
    "pages": 10,
    "current": 1,
    "size": 10,
    "records": []
  }
}
```

**错误响应**
```json
{
  "code": 500,
  "message": "错误信息",
  "data": null
}
```

## 功能特性

### 已完成功能

✅ 无人机信息录入  
✅ 无人机信息查询（支持多条件筛选）  
✅ 无人机信息修改  
✅ 无人机信息删除（逻辑删除）  
✅ 分页展示  
✅ 请求日志拦截器  
✅ 全局异常处理  
✅ 跨域支持  
✅ SQLite/MySQL双数据库支持  

### 待扩展功能

- 用户认证和授权
- 无人机飞行记录管理
- 维护保养提醒
- 数据统计报表
- 导入导出Excel
- 图片上传和管理

## 开发规范

本项目遵循以下开发规范：

1. **四层架构**: Controller → Service → Repository → Domain
2. **接口和实现分离**: Service接口和实现类放在不同包
3. **注解优先**: 尽量使用注解，减少XML配置
4. **统一响应**: 所有API返回统一的Result格式
5. **异常处理**: 使用全局异常处理器
6. **日志记录**: 拦截器记录所有请求信息

## 注意事项

1. 首次启动时会自动创建数据库表结构
2. 前端通过Vite代理转发API请求到后端
3. 删除操作为逻辑删除，数据不会真正从数据库移除
4. SQLite适合开发和测试，生产环境建议使用MySQL

## 许可证

MIT License

## 联系方式

如有问题，请提交Issue或联系开发者。
