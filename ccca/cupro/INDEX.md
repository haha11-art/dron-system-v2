# 无人机信息管理系统 - 文档索引

欢迎使用无人机信息管理系统！本文档索引帮助您快速找到所需信息。

---

## 🚀 快速开始

**新手必读**（按顺序阅读）：

1. [快速启动指南](QUICK_START.md) - 5分钟启动系统
2. [完整README](DRONE_README.md) - 系统介绍和使用说明
3. [项目检查清单](CHECKLIST.md) - 功能完成情况

---

## 📚 文档分类

### 1️⃣ 需求与设计

| 文档 | 路径 | 说明 |
|------|------|------|
| 产品规格 | [harness-collab/01-product-specs/drone-management-spec.md](harness-collab/01-product-specs/drone-management-spec.md) | 功能需求和用户故事 |
| 技术设计 | [harness-collab/02-design-docs/drone-management-design.md](harness-collab/02-design-docs/drone-management-design.md) | 架构设计和技术方案 |

**适合人群**: 产品经理、架构师、开发人员

---

### 2️⃣ API文档

| 文档 | 路径 | 说明 |
|------|------|------|
| API接口文档 | [harness-collab/04-api-docs/drone-api.md](harness-collab/04-api-docs/drone-api.md) | 完整的API接口说明 |

**适合人群**: 前端开发、后端开发、测试人员

**快速查找**:
- [查询列表API](harness-collab/04-api-docs/drone-api.md#1-分页查询无人机列表)
- [新增API](harness-collab/04-api-docs/drone-api.md#3-新增无人机)
- [更新API](harness-collab/04-api-docs/drone-api.md#4-更新无人机信息)
- [删除API](harness-collab/04-api-docs/drone-api.md#5-删除无人机)

---

### 3️⃣ 开发与测试

| 文档 | 路径 | 说明 |
|------|------|------|
| 执行计划 | [harness-collab/03-exec-plans/drone-management-exec-plan.md](harness-collab/03-exec-plans/drone-management-exec-plan.md) | 开发计划和测试记录 |
| 补充说明 | [SUPPLEMENT.md](SUPPLEMENT.md) | 待补充功能和优化建议 |

**适合人群**: 开发人员、测试人员

---

### 4️⃣ 项目总结

| 文档 | 路径 | 说明 |
|------|------|------|
| 项目总结 | [PROJECT_SUMMARY.md](PROJECT_SUMMARY.md) | 完整的项目总结报告 |
| 检查清单 | [CHECKLIST.md](CHECKLIST.md) | 功能完成情况检查 |

**适合人群**: 项目经理、技术负责人

---

## 🔍 按场景查找

### 场景1: 我要启动系统

👉 阅读 [快速启动指南](QUICK_START.md)

**关键步骤**:
1. 安装JDK、Maven、Node.js
2. 运行 `start-drone-system.ps1` 脚本
3. 访问 http://localhost:3000

---

### 场景2: 我要了解系统架构

👉 阅读以下文档：
- [技术设计文档](harness-collab/02-design-docs/drone-management-design.md) - 架构图和技术栈
- [项目总结 - 技术亮点](PROJECT_SUMMARY.md#-技术亮点) - 核心技术特性

---

### 场景3: 我要调用API

👉 阅读 [API接口文档](harness-collab/04-api-docs/drone-api.md)

**快速参考**:
```javascript
// 查询列表
GET /api/v1/drones?current=1&size=10

// 新增
POST /api/v1/drones
{ "model": "DJI Mavic 3", ... }

// 更新
PUT /api/v1/drones/1
{ "id": 1, "model": "...", ... }

// 删除
DELETE /api/v1/drones/1
```

---

### 场景4: 我要修改代码

👉 先阅读：
1. [技术设计文档 - 分层架构](harness-collab/02-design-docs/drone-management-design.md#4-分层架构设计)
2. [Harness架构约束](harness-collab/05-methodology/architecture-constraints.md)

**代码位置**:
- 后端: `baseplatform/src/main/java/com/md/basePlatform/`
- 前端: `frontend/src/`

---

### 场景5: 我要部署到生产环境

👉 阅读：
1. [补充说明 - 部署建议](SUPPLEMENT.md#-部署建议)
2. [补充说明 - 安全加固](SUPPLEMENT.md#-安全加固建议)

**注意事项**:
- ⚠️ 需要实现用户认证
- ⚠️ 需要配置HTTPS
- ⚠️ 建议使用MySQL而非SQLite
- ⚠️ 需要添加监控和日志

---

### 场景6: 我遇到了问题

👉 查看：
1. [快速启动指南 - 常见问题](QUICK_START.md#常见问题)
2. [完整README](DRONE_README.md)

**常见问题**:
- [端口被占用怎么办？](QUICK_START.md#q1-端口被占用怎么办)
- [Maven下载依赖很慢？](QUICK_START.md#q2-maven下载依赖很慢)
- [前端无法连接后端？](QUICK_START.md#q4-前端无法连接后端)

---

### 场景7: 我要了解项目进度

👉 查看：
1. [检查清单](CHECKLIST.md) - 功能完成度统计
2. [执行计划](harness-collab/03-exec-plans/drone-management-exec-plan.md) - 开发阶段记录
3. [功能资产表](harness-collab/func.md) - 功能状态跟踪

---

### 场景8: 我要扩展功能

👉 阅读：
1. [补充说明](SUPPLEMENT.md) - 待实现功能列表
2. [技术设计文档](harness-collab/02-design-docs/drone-management-design.md) - 现有架构

**推荐扩展**:
- 🔴 用户认证和授权
- 🟡 单元测试
- 🟡 文件上传
- 🟢 数据导入导出

---

## 📖 按角色查找

### 👨‍💻 前端开发者

**必读文档**:
- [API接口文档](harness-collab/04-api-docs/drone-api.md)
- [快速启动指南](QUICK_START.md)

**代码位置**:
- 组件: `frontend/src/views/DroneManagement.vue`
- API: `frontend/src/api/drone.js`
- 工具: `frontend/src/utils/request.js`

---

### 👨‍💻 后端开发者

**必读文档**:
- [技术设计文档](harness-collab/02-design-docs/drone-management-design.md)
- [Harness架构约束](harness-collab/05-methodology/architecture-constraints.md)

**代码位置**:
- Controller: `baseplatform/.../controller/DroneController.java`
- Service: `baseplatform/.../service/DroneService.java`
- Repository: `baseplatform/.../repository/DroneMapper.java`

---

### 🧪 测试人员

**必读文档**:
- [产品规格文档](harness-collab/01-product-specs/drone-management-spec.md)
- [执行计划](harness-collab/03-exec-plans/drone-management-exec-plan.md)

**测试重点**:
- CRUD功能测试
- 边界条件测试
- 性能测试

---

### 📊 项目经理

**必读文档**:
- [项目总结](PROJECT_SUMMARY.md)
- [检查清单](CHECKLIST.md)
- [功能资产表](harness-collab/func.md)

**关注点**:
- 功能完成度
- 技术风险
- 下一步计划

---

### 🎓 学习者

**推荐阅读顺序**:
1. [快速启动指南](QUICK_START.md) - 先跑起来
2. [完整README](DRONE_README.md) - 了解整体
3. [项目总结](PROJECT_SUMMARY.md) - 深入学习
4. [技术设计文档](harness-collab/02-design-docs/drone-management-design.md) - 理解架构

**学习要点**:
- Spring Boot实战
- Vue 3开发
- MyBatis使用
- 工程化规范

---

## 🔗 外部资源

### Harness工程管理

- [Harness README](README.md) - Harness模板介绍
- [AI协作协议](harness-collab/AGENTS.md) - AI辅助开发规范
- [开发工作流](harness-collab/05-methodology/dev-workflow.md) - 六阶段流程
- [架构约束](harness-collab/05-methodology/architecture-constraints.md) - 四层架构规则

### 技术文档

- [Spring Boot官方文档](https://spring.io/projects/spring-boot)
- [Vue 3官方文档](https://vuejs.org/)
- [MyBatis官方文档](https://mybatis.org/mybatis-3/)
- [Bootstrap 4文档](https://getbootstrap.com/docs/4.6/)

---

## 📝 文档更新记录

| 日期 | 版本 | 更新内容 | 更新人 |
|------|------|---------|--------|
| 2024-01-15 | v1.0 | 初始版本，创建所有核心文档 | AI Assistant |

---

## 💡 使用技巧

### 快速搜索

在VS Code或IDE中：
- `Ctrl+P` (Windows) / `Cmd+P` (Mac) - 快速打开文件
- `Ctrl+Shift+F` - 全局搜索
- `Ctrl+F` - 当前文件搜索

### 文档导航

- 使用浏览器的"查找"功能（Ctrl+F）快速定位
- 点击Markdown链接直接跳转
- 使用IDE的Markdown预览功能

---

## ❓ 常见问题

**Q: 文档太多，我该从哪里开始？**  
A: 先看 [快速启动指南](QUICK_START.md)，系统跑起来后再看其他文档。

**Q: 我想了解某个具体功能如何实现？**  
A: 查看 [技术设计文档](harness-collab/02-design-docs/drone-management-design.md) 和对应源代码。

**Q: 如何贡献代码或文档？**  
A: 遵循Harness规范，先更新设计文档，再编码实现。

**Q: 文档有错误怎么办？**  
A: 提交Issue或直接修改后提交PR。

---

## 🎯 下一步

根据您的角色和需求：

- **开发者**: 阅读 [快速启动指南](QUICK_START.md) → 启动系统 → 阅读 [API文档](harness-collab/04-api-docs/drone-api.md)
- **学习者**: 阅读 [项目总结](PROJECT_SUMMARY.md) → 理解架构 → 阅读源码
- **管理者**: 阅读 [检查清单](CHECKLIST.md) → 评估进度 → 规划下一步

---

**最后更新**: 2024-01-15  
**文档版本**: v1.0  
**维护者**: AI Assistant

---

**祝您使用愉快！** 🎉
