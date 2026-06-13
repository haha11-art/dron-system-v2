# 无人机信息管理系统 - 技术设计文档

## 1. 系统架构

### 1.1 整体架构图

```mermaid
graph TB
    subgraph Frontend["前端层 (Vue 3)"]
        A[无人机管理页面]
        B[API调用模块]
    end
    
    subgraph Backend["后端层 (Spring Boot)"]
        C[Controller层<br/>REST API]
        D[Interceptor层<br/>请求日志拦截]
        E[Service层<br/>业务逻辑]
        F[Repository层<br/>MyBatis Mapper]
        G[Domain层<br/>实体和DTO]
    end
    
    subgraph Database["数据层"]
        H[(SQLite/MySQL)]
    end
    
    A --> B
    B -->|HTTP/JSON| C
    C --> D
    D --> E
    E --> F
    F --> G
    F --> H
```

### 1.2 技术栈

| 层级 | 技术选型 | 版本 |
|------|---------|------|
| 前端框架 | Vue 3 | 3.x |
| UI组件库 | Bootstrap 4 | 4.6.x |
| HTTP客户端 | Axios | 1.x |
| 后端框架 | Spring Boot | 2.2.x |
| Web容器 | Tomcat (内嵌) | 9.x |
| 持久层 | MyBatis | 3.5.x |
| 数据库连接池 | Druid | 1.2.x |
| 安全框架 | Apache Shiro | 1.7.x |
| 验证框架 | Hibernate Validation | 6.0.x |
| 数据库 | SQLite / MySQL | 可切换 |
| 构建工具 | Maven | 3.x |

## 2. 接口设计（REST API）

### 2.1 无人机管理API

| 方法 | 路径 | 说明 | 请求参数 | 响应 |
|------|------|------|---------|------|
| GET | /api/v1/drones | 查询无人机列表 | page, size, model, status | PageResult\<DroneVO\> |
| GET | /api/v1/drones/{id} | 获取单个无人机详情 | id (path) | Result\<DroneVO\> |
| POST | /api/v1/drones | 新增无人机 | DroneDTO | Result\<Long\> |
| PUT | /api/v1/drones/{id} | 更新无人机信息 | id (path), DroneDTO | Result\<Boolean\> |
| DELETE | /api/v1/drones/{id} | 删除无人机 | id (path) | Result\<Boolean\> |

### 2.2 统一响应格式

```json
{
  "code": 200,
  "message": "success",
  "data": {}
}
```

分页响应格式：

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

## 3. 数据模型

### 3.1 数据库表结构

```sql
CREATE TABLE sys_drone (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    drone_code VARCHAR(50) NOT NULL UNIQUE COMMENT '无人机编号',
    model VARCHAR(100) NOT NULL COMMENT '型号名称',
    serial_number VARCHAR(100) NOT NULL COMMENT '序列号',
    manufacturer VARCHAR(100) COMMENT '制造商',
    purchase_date DATE COMMENT '购买日期',
    purchase_price DECIMAL(10,2) COMMENT '购买价格',
    max_flight_time INT COMMENT '最大飞行时间(分钟)',
    max_flight_distance INT COMMENT '最大飞行距离(米)',
    max_flight_altitude INT COMMENT '最大飞行高度(米)',
    max_payload INT COMMENT '最大载重(克)',
    camera_resolution VARCHAR(50) COMMENT '摄像头分辨率',
    gps_enabled TINYINT DEFAULT 1 COMMENT 'GPS定位(0-否,1-是)',
    status VARCHAR(20) DEFAULT '正常' COMMENT '状态',
    storage_location VARCHAR(200) COMMENT '存放位置',
    responsible_person VARCHAR(50) COMMENT '负责人',
    last_maintenance_date DATE COMMENT '最后维护日期',
    remark VARCHAR(500) COMMENT '备注',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by VARCHAR(50) COMMENT '创建人',
    update_by VARCHAR(50) COMMENT '更新人',
    deleted TINYINT DEFAULT 0 COMMENT '删除标记(0-未删除,1-已删除)',
    INDEX idx_model (model),
    INDEX idx_serial_number (serial_number),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='无人机信息表';
```

### 3.2 领域实体类

**包路径**: `com.md.basePlatform.domain`

- **Drone**: 无人机实体类（对应数据库表）
- **DroneQuery**: 无人机查询条件DTO
- **DroneVO**: 无人机视图对象（返回给前端）

## 4. 分层架构设计

### 4.1 包结构

```
com.md.basePlatform
├── config/                    # 配置类
│   ├── DataSourceConfig.java         # 数据源配置
│   ├── MyBatisConfig.java            # MyBatis配置
│   ├── ShiroConfig.java              # Shiro安全配置
│   └── CorsConfig.java               # 跨域配置
├── common/                    # 公共类
│   ├── Result.java                   # 统一响应结果
│   ├── PageResult.java               # 分页响应结果
│   └── Constants.java                # 常量定义
├── exception/                 # 异常处理
│   ├── BusinessException.java        # 业务异常
│   └── GlobalExceptionHandler.java   # 全局异常处理器
├── interceptor/               # 拦截器
│   └── RequestLogInterceptor.java    # 请求日志拦截器
├── controller/                # 控制器层
│   └── DroneController.java          # 无人机管理控制器
├── service/                   # 服务层
│   ├── DroneService.java             # 服务接口
│   └── impl/
│       └── DroneServiceImpl.java     # 服务实现
├── repository/                # 数据访问层
│   └── DroneMapper.java              # MyBatis Mapper
└── domain/                    # 领域层
    ├── Drone.java                    # 无人机实体
    ├── DroneQuery.java               # 查询条件
    └── DroneVO.java                  # 视图对象
```

### 4.2 依赖关系

```
Controller → Service → Repository → Domain
                ↓
              Domain
```

## 5. 数据库配置

### 5.1 多数据库支持策略

通过Spring Profile实现数据库自由切换：

- **application-sqlite.yml**: SQLite数据库配置
- **application-mysql.yml**: MySQL数据库配置
- **application.yml**: 公共配置，通过`spring.profiles.active`指定激活的profile

### 5.2 数据源配置

使用Alibaba Druid连接池，配置如下：
- 初始连接数: 5
- 最小空闲连接: 5
- 最大活跃连接: 20
- 连接超时时间: 30秒

## 6. 安全设计

### 6.1 Shiro安全配置

- 启用Shiro过滤器链
- 配置匿名访问路径（登录接口、静态资源）
- 配置需要认证的路径（API接口）
- 使用JWT或Session进行身份验证

### 6.2 拦截器设计

**RequestLogInterceptor**: 
- 记录所有HTTP请求的方法、URL、IP、耗时
- 打印到控制台或日志文件
- 不影响业务流程

## 7. 前端设计

### 7.1 页面结构

```
frontend/
├── src/
│   ├── api/
│   │   └── drone.js              # 无人机API调用
│   ├── views/
│   │   └── DroneManagement.vue   # 无人机管理页面
│   ├── router/
│   │   └── index.js              # 路由配置
│   ├── utils/
│   │   └── request.js            # Axios封装
│   └── App.vue
├── package.json
└── vite.config.js
```

### 7.2 功能模块

**无人机管理页面**包含：
- 搜索区域：型号、状态筛选
- 操作按钮：新增、批量删除
- 数据表格：展示无人机列表（分页）
- 编辑弹窗：新增/编辑无人机信息
- 删除确认：二次确认对话框

## 8. 技术选型理由

### 8.1 为什么选择MyBatis而非JPA？

- 更灵活的SQL控制
- 更适合复杂查询场景
- 符合国内开发习惯
- 便于SQL优化

### 8.2 为什么选择Druid连接池？

- 强大的监控功能
- SQL防注入保护
- 高性能连接管理
- 阿里巴巴开源，社区活跃

### 8.3 为什么前后端分离？

- 职责清晰，便于维护
- 前端可独立部署
- 支持多端接入（Web、移动端）
- 便于团队协作

## 9. 风险与应对

### 9.1 技术风险

| 风险 | 影响 | 应对措施 |
|------|------|---------|
| SQLite性能不足 | 高并发下响应慢 | 生产环境使用MySQL，SQLite仅用于开发测试 |
| MyBatis配置复杂 | 开发效率低 | 使用注解方式，减少XML配置 |
| 跨域问题 | 前后端联调失败 | 配置CORS允许跨域访问 |

### 9.2 业务风险

| 风险 | 影响 | 应对措施 |
|------|------|---------|
| 需求变更 | 返工成本高 | 采用敏捷开发，快速迭代 |
| 数据量增长 | 查询性能下降 | 添加索引，分页查询 |

## 10. 开发计划

### 阶段一：后端基础框架搭建（1-2天）
- 配置Spring Boot项目
- 集成MyBatis、Druid、Shiro
- 实现统一响应和异常处理
- 配置多数据源支持

### 阶段二：核心业务开发（2-3天）
- 实现无人机CRUD功能
- 实现请求日志拦截器
- 编写单元测试

### 阶段三：前端开发（2-3天）
- 搭建Vue 3项目
- 实现无人机管理页面
- 集成Bootstrap 4 UI

### 阶段四：联调测试（1-2天）
- 前后端联调
- 功能测试
- 性能优化

### 阶段五：文档完善（1天）
- 编写API文档
- 更新功能资产表
