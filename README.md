# AgileBoard · 研发项目协同与任务流转平台

面向研发团队的微服务项目协作与审批管理系统，支持项目创建、任务指派、角色权限划分与流程化审批，具备统一入口、服务容错与重复执行控制能力。

## 技术栈

- **后端框架**：Spring Boot 2.7 / Spring Cloud Alibaba（Nacos、Gateway、OpenFeign、Sentinel）/ MyBatis-Plus
- **存储与中间件**：MySQL 8 / Redis / Redisson / Flowable
- **前端工程**：Vue / Element UI
- **运维监控**：Docker / Spring Boot Admin

## 系统架构

```mermaid
flowchart LR
    UI["浏览器 / agileboard-ui (Vue)"] --> GW["agileboard-gateway (6880)<br/>统一鉴权 · 请求体缓存 · Sentinel 限流"]

    GW --> AUTH["agileboard-auth (6800)<br/>登录认证与 Token 签发"]
    GW --> SYS["agileboard-system (6801)<br/>用户 · 角色 · 菜单 · 字典"]
    GW --> PROJ["agileboard-project (6806)<br/>项目 · 阶段 · 任务 · 成员"]
    GW --> WF["agileboard-workflow (6808)<br/>Flowable 审批流 · 全局监听器"]
    GW --> JOB["agileboard-job (6803)<br/>Quartz 定时调度"]

    AUTH <-->|OpenFeign + InnerAuth| SYS
    WF <-->|OpenFeign + 桥接表回调| PROJ

    AUTH & SYS & PROJ & WF & JOB --> NACOS[("Nacos<br/>注册中心 / 配置中心")]
    AUTH & GW & JOB --> REDIS[("Redis / Redisson<br/>登录态 · 分布式锁")]
    SYS & PROJ & WF & JOB --> MYSQL[("MySQL 8<br/>分库持久化")]
```

## 模块划分

| 模块 | 端口 | 说明 |
| --- | --- | --- |
| `agileboard-gateway` | 6880 | 统一网关：动态路由、JWT+Redis 鉴权、请求体缓存、Sentinel 限流 |
| `agileboard-auth` | 6800 | 认证中心：登录认证、Token 签发与登出清理 |
| `agileboard-base` | - | 公共组件库：核心工具、安全鉴权切面、Redisson 分布式锁、多数据源、Seata、Swagger |
| `agileboard-api` | - | 服务间 OpenFeign 接口与 `FallbackFactory` 降级定义 |
| `agileboard-modules/agileboard-system` | 6801 | 系统管理：用户、角色、部门、菜单、字典与操作日志 |
| `agileboard-modules/agileboard-project` | 6806 | 核心业务：项目管理、项目阶段、任务流转、成员与动态日志 |
| `agileboard-modules/agileboard-workflow` | 6808 | 工作流引擎：Flowable 流程部署、审批流转与全局事件监听 |
| `agileboard-modules/agileboard-job` | 6803 | 定时任务：Quartz 调度管理 |
| `agileboard-modules/agileboard-gen` | 6802 | 代码生成器 |
| `agileboard-monitor` | 6888 | Spring Boot Admin 监控中心 |
| `agileboard-ui` | 80 | Vue 前端工程 |

## 核心实现亮点

1. **网关统一鉴权与全局拦截**：基于 Spring Cloud Gateway 实现统一鉴权（JWT + Redis 存登录态实现踢人与续期）与全局拦截，并配置 `CacheRequestFilter` 缓存请求体解决下游取参为空的问题。
2. **跨服务调用与安全防线**：基于 OpenFeign 实现跨服务调用与用户请求头透传，在网关层清除外部 `from-source` 头并配合 `@InnerAuth` + AOP 防止内部接口越权访问，同时集成 Sentinel 实现 `FallbackFactory` 降级兜底。
3. **定时任务重复执行控制**：接入 Redisson 分布式锁控制定时任务并发执行，通过 `tryLock` 指定等待时间且不指定租约时间触发 WatchDog 自动续期，避免多实例重复执行。
4. **审批流回调联动**：在既有 Flowable 审批流程中补充全局流程结束监听器，通过业务桥接表在审批通过后自动回调更新任务状态。
5. **慢 SQL 排查与优化**：针对任务列表慢 SQL 进行排查与优化，补建 `(project_id, status, deadline)` 联合索引并将循环查库 N+1 改写为批量 `IN` 查询 + 内存拼装，平均响应时间由 5 秒降至 400 毫秒以内。

## 本地快速启动

1. **准备中间件**：启动 MySQL、Redis、Nacos（2.2.x）。
2. **初始化数据库**：依次导入 `sql/` 目录下的初始化脚本（`agileboard_nacos.sql`、`agileboard-system.sql`、`agileboard-project.sql`、`agileboard-workflow.sql`、`agileboard-gen.sql`、`agileboard_seata.sql`）。
3. **启动后端服务**：建议顺序 `agileboard-auth` → `agileboard-system` → `agileboard-gateway` → `agileboard-project` → `agileboard-workflow`。
4. **启动前端**：
   ```bash
   cd agileboard-ui
   npm install
   # Node 18+ 如遇 OpenSSL 兼容性问题可设置 NODE_OPTIONS=--openssl-legacy-provider
   npm run dev
   ```

## 已知问题与后续计划

- **审批流历史节点高亮**：审批被驳回或退回至指定节点后，前端历史流程图中的驳回路径高亮样式还不够直观，计划后续完善节点状态着色逻辑。
- **单元测试覆盖率**：目前仅覆盖核心工具与局部接口，后续计划补充任务状态流转、分布式锁并发防重等模块的回归单元测试。
- **容器化监控完善**：当前已完成基础微服务与中间件的 Docker 编排，计划继续完善生产环境健康检查与告警通知链路。

## License

本项目遵循 MIT 开源协议（详见 [LICENSE](./LICENSE)），在开源微服务实践基础上整理、重构与优化。
