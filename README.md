<div align="center">

# 🌾 农产品供需匹配平台

**基于 Spring Boot + Vue 3 的全栈农产品供需信息对接系统**

*为农户和采购商搭建高效、透明的农产品供需对接桥梁*

[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7.18-brightgreen?style=flat-square&logo=springboot)](https://spring.io/projects/spring-boot)
[![Vue](https://img.shields.io/badge/Vue-3.4.38-42b883?style=flat-square&logo=vuedotjs)](https://vuejs.org)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=flat-square&logo=mysql)](https://www.mysql.com)
[![MyBatis-Plus](https://img.shields.io/badge/MyBatis--Plus-3.5.3-blue?style=flat-square)](https://baomidou.com)
[![Element Plus](https://img.shields.io/badge/Element%20Plus-2.8.4-409EFF?style=flat-square)](https://element-plus.org)
[![JDK](https://img.shields.io/badge/JDK-8-orange?style=flat-square&logo=java)](https://www.oracle.com/java/)
[![Vite](https://img.shields.io/badge/Vite-5.x-646CFF?style=flat-square&logo=vite)](https://vitejs.dev)
[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg?style=flat-square)](LICENSE)

[![Gitee](https://img.shields.io/badge/Gitee-仓库-C71D23?style=flat-square&logo=gitee)](https://gitee.com/zcarryhub/zcarryhub-agricultural-platform)
[![GitHub](https://img.shields.io/badge/GitHub-仓库-181717?style=flat-square&logo=github)](https://github.com/zcarryhub/zcarryhub-agricultural-platform)

---

> 📦 **更多 Java 开源项目、毕业设计源码、技术教程**，请访问 → [**ZcarryHub | zcarry.cn**](https://zcarry.cn)
>
> 专注 Java 源码分享，提供高质量开源项目与完整文档支持。

</div>

---

## 📋 目录

- [项目简介](#-项目简介)
- [技术栈](#️-技术栈)
- [系统架构](#-系统架构)
- [功能模块](#-功能模块)
- [系统截图](#-系统截图)
- [快速启动](#-快速启动)
- [接口文档](#-接口文档)
- [项目结构](#-项目结构)
- [常见问题](#-常见问题)
- [更多项目](#-更多项目)
- [许可证](#-许可证)

---

## 🌾 项目简介

**农产品供需匹配平台** 是一个面向农户、采购商和管理员的 B/S 架构全栈 Web 应用。

系统围绕农产品供需信息的核心流程——**发布 → 审核 → 匹配 → 沟通**，为农业生产者和采购商提供一站式信息对接平台。管理员可对平台信息进行审核、管理，平台还支持智能推荐功能，帮助用户快速找到匹配的供需对象。

### ✨ 核心亮点

| 特性 | 说明 |
|------|------|
| 🔐 三角色体系 | 管理员、农户、采购商三种角色，权限分明 |
| 🤖 智能匹配 | 基于品种的自动供需匹配推荐算法 |
| 📋 审核流程 | 供需信息需管理员审核通过后上架，保障信息质量 |
| 💬 在线沟通 | 农户与采购商实时留言，促进交易对接 |
| 📊 数据统计 | 热门品种排行、供需匹配率、地区分布可视化 |
| 🎨 现代 UI | 基于 Element Plus 组件库，界面简洁美观 |
| 🏗️ 前后端分离 | Spring Boot RESTful API + Vue 3 SPA 架构 |

---

## 🛠️ 技术栈

### 后端

| 技术 | 版本 | 说明 |
|------|------|------|
| Spring Boot | 2.7.18 | 核心框架，提供 RESTful API |
| MyBatis-Plus | 3.5.3 | ORM 框架，简化数据库操作 |
| MySQL | 8.0 | 关系型数据库 |
| JDK | 1.8 | Java 运行环境 |
| Lombok | — | 简化 Java Bean 开发 |

### 前端

| 技术 | 版本 | 说明 |
|------|------|------|
| Vue.js | 3.4.38 | 渐进式 JavaScript 框架 |
| Vite | 5.x | 新一代前端构建工具 |
| Element Plus | 2.8.4 | Vue 3 组件库 |
| Vue Router | 4.x | 单页面路由管理 |
| Axios | 1.x | HTTP 请求库 |

---

## 🏛️ 系统架构

```
┌─────────────────────────────────────────────────────┐
│                    前端 (Vue 3 + Vite)                │
│              Element Plus · Axios · Vue Router        │
├─────────────────────────────────────────────────────┤
│                 RESTful API (HTTP/JSON)               │
├─────────────────────────────────────────────────────┤
│              后端 (Spring Boot 2.7)                   │
│           Controller → Service → Mapper               │
├─────────────────────────────────────────────────────┤
│            MyBatis-Plus (ORM 持久层)                  │
├─────────────────────────────────────────────────────┤
│                  MySQL 8.0 数据库                     │
└─────────────────────────────────────────────────────┘
```

---

## 📦 功能模块

### 管理员（Admin）

| 模块 | 功能 |
|------|------|
| 控制台 | 总用户数、总供应/需求数、今日匹配统计 |
| 信息审核 | 供应/需求审核列表，支持通过/驳回操作 |
| 用户管理 | 用户列表查询、启用/禁用账户 |
| 供应管理 | 查看全部供应信息、强制下架 |
| 需求管理 | 查看全部需求信息、强制关闭 |
| 数据统计 | 热门品种排行、匹配率、地区分布 |
| 系统设置 | 平台名称、管理员密码配置 |

### 农户（Farmer）

| 模块 | 功能 |
|------|------|
| 个人首页 | 供应总数、待审核数、已上架数统计 |
| 发布供应 | 填写品种、数量、价格、产地等信息 |
| 我的供应 | 查看/编辑/下架已发布供应 |
| 推荐需求 | 智能匹配品种对应的活跃需求 |
| 留言管理 | 查看与采购商的沟通记录 |
| 个人信息 | 查看/修改个人资料 |

### 采购商（Buyer）

| 模块 | 功能 |
|------|------|
| 个人首页 | 需求总数、已匹配数、意向货源统计 |
| 发布需求 | 填写品种、数量、期望价格、收货地址等 |
| 我的需求 | 查看/编辑/关闭已发布需求 |
| 推荐供应 | 智能匹配品种对应的已上架供应 |
| 留言管理 | 查看与农户的沟通记录 |
| 个人信息 | 查看/修改个人资料 |

---

## 📸 系统截图

### 👨‍💼 管理员端

<table>
  <tr>
    <td align="center"><img src="screenshots/admin/dashboard.png" width="380" /><br/><b>控制台</b></td>
    <td align="center"><img src="screenshots/admin/review.png" width="380" /><br/><b>信息审核</b></td>
  </tr>
  <tr>
    <td align="center"><img src="screenshots/admin/user-management.png" width="380" /><br/><b>用户管理</b></td>
    <td align="center"><img src="screenshots/admin/supply-management.png" width="380" /><br/><b>供应管理</b></td>
  </tr>
  <tr>
    <td align="center"><img src="screenshots/admin/demand-management.png" width="380" /><br/><b>需求管理</b></td>
    <td align="center"><img src="screenshots/admin/statistics.png" width="380" /><br/><b>数据统计</b></td>
  </tr>
  <tr>
    <td align="center" colspan="2"><img src="screenshots/admin/settings.png" width="380" /><br/><b>系统设置</b></td>
  </tr>
</table>

### 👨‍🌾 农户端

<table>
  <tr>
    <td align="center"><img src="screenshots/farmer/dashboard.png" width="380" /><br/><b>个人首页</b></td>
    <td align="center"><img src="screenshots/farmer/publish-supply.png" width="380" /><br/><b>发布供应</b></td>
  </tr>
  <tr>
    <td align="center"><img src="screenshots/farmer/my-supply.png" width="380" /><br/><b>我的供应</b></td>
    <td align="center"><img src="screenshots/farmer/recommend-demand.png" width="380" /><br/><b>推荐需求</b></td>
  </tr>
  <tr>
    <td align="center"><img src="screenshots/farmer/messages.png" width="380" /><br/><b>留言管理</b></td>
    <td align="center"><img src="screenshots/farmer/profile.png" width="380" /><br/><b>个人信息</b></td>
  </tr>
</table>

### 🛒 采购商端

<table>
  <tr>
    <td align="center"><img src="screenshots/buyer/dashboard.png" width="380" /><br/><b>个人首页</b></td>
    <td align="center"><img src="screenshots/buyer/publish-demand.png" width="380" /><br/><b>发布需求</b></td>
  </tr>
  <tr>
    <td align="center"><img src="screenshots/buyer/my-demand.png" width="380" /><br/><b>我的需求</b></td>
    <td align="center"><img src="screenshots/buyer/recommend-supply.png" width="380" /><br/><b>推荐供应</b></td>
  </tr>
  <tr>
    <td align="center"><img src="screenshots/buyer/messages.png" width="380" /><br/><b>留言管理</b></td>
    <td align="center"><img src="screenshots/buyer/profile.png" width="380" /><br/><b>个人信息</b></td>
  </tr>
</table>

---

## 🚀 快速启动

### 环境要求

- **JDK** 1.8+
- **Maven** 3.6+
- **Node.js** 16+（推荐 20.x）
- **MySQL** 8.0
- **npm** 或 **yarn**

### 一、数据库初始化

1. 创建 MySQL 数据库，执行 `backend/src/main/resources/schema.sql`：

```bash
mysql -u root -p < backend/src/main/resources/schema.sql
```

2. 修改数据库连接配置 `backend/src/main/resources/application.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/agricultural?useUnicode=true&characterEncoding=utf-8&serverTimezone=Asia/Shanghai
    username: your_username
    password: your_password
```

### 二、启动后端

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

后端服务默认运行在 `http://localhost:8080`。

### 三、启动前端

```bash
cd frontend
npm install
npm run dev
```

前端开发服务器运行在 `http://localhost:5173`。

### 四、访问系统

打开浏览器访问 `http://localhost:5173`，使用以下测试账号登录：

| 角色 | 账号 | 密码 |
|------|------|------|
| 管理员 | admin | admin123 |
| 农户 | farmer001 | 123456 |
| 采购商 | buyer001 | 123456 |

---

## 📖 接口文档

项目包含完整的 REST API 接口文档，详见仓库根目录：

- **Word 版本**：`农产品供需匹配平台_接口文档.docx`
- **PDF 版本**：`农产品供需匹配平台_接口文档.pdf`

### 接口概览

| 模块 | 接口数 | 路由前缀 |
|------|--------|----------|
| 公共接口 | 1 | `/api/login` |
| 管理员接口 | 14 | `/api/admin/**` |
| 农户接口 | 11 | `/api/farmer/**` |
| 采购商接口 | 11 | `/api/buyer/**` |

统一响应格式：

```json
{
  "code": 200,
  "msg": "成功",
  "data": { ... }
}
```

---

## 📂 项目结构

```
zcarryhub-agricultural-platform/
├── backend/                          # 后端 Spring Boot 项目
│   ├── pom.xml                       # Maven 依赖配置
│   └── src/main/
│       ├── java/com/wuanwen/agricultural/
│       │   ├── AgriculturalApplication.java   # 启动类
│       │   ├── LoginController.java           # 登录接口
│       │   ├── common/                        # 公共类（Result、LoginRequest）
│       │   ├── config/                        # 配置类（MyBatis-Plus、CORS）
│       │   ├── entity/                        # 实体类
│       │   ├── mapper/                        # MyBatis-Plus Mapper
│       │   ├── admin/                         # 管理员模块
│       │   │   ├── controller/
│       │   │   └── service/
│       │   ├── farmer/                        # 农户模块
│       │   │   ├── controller/
│       │   │   └── service/
│       │   └── buyer/                         # 采购商模块
│       │       ├── controller/
│       │       └── service/
│       └── resources/
│           ├── application.yml                 # 应用配置
│           └── schema.sql                      # 数据库初始化脚本
├── frontend/                         # 前端 Vue 3 项目
│   ├── package.json                  # npm 依赖配置
│   ├── vite.config.js                # Vite 构建配置
│   └── src/
│       ├── api/                      # API 请求封装
│       ├── router/                   # 路由配置
│       ├── stores/                   # 状态管理
│       ├── views/                    # 页面组件
│       │   ├── login/                # 登录页
│       │   ├── admin/                # 管理员页面
│       │   ├── farmer/               # 农户页面
│       │   └── buyer/                # 采购商页面
│       └── App.vue                   # 根组件
├── screenshots/                      # 系统截图
│   ├── admin/                        # 管理员端截图
│   ├── farmer/                       # 农户端截图
│   └── buyer/                        # 采购商端截图
├── LICENSE                           # Apache 2.0 开源协议
└── README.md                         # 项目说明文档
```

---

## ❓ 常见问题

**Q：启动后端报错找不到数据库？**

确保已执行 `schema.sql` 创建数据库和表，并检查 `application.yml` 中的数据库连接信息。

**Q：前端 `npm install` 报 ERESOLVE 错误？**

项目依赖已适配 Node.js 20 + Vite 5，如遇版本冲突，可尝试：

```bash
npm install --legacy-peer-deps
```

**Q：端口 8080 被占用？**

修改 `backend/src/main/resources/application.yml` 中的 `server.port` 配置。

**Q：如何部署到生产环境？**

```bash
# 后端打包
cd backend
mvn clean package -DskipTests
java -jar target/agricultural-platform-1.0.0.jar

# 前端构建
cd frontend
npm run build
# 将 dist/ 目录部署到 Nginx 等 Web 服务器
```

---

## 🌐 更多项目

<div align="center">

<a href="https://zcarry.cn" target="_blank">
  <img src="https://img.shields.io/badge/ZcarryHub-Java%20源码分享平台-2E7D32?style=for-the-badge&logo=github" alt="ZcarryHub" />
</a>

**👆 访问 ZcarryHub，获取更多优质 Java 开源项目 👆**

🔗 [zcarry.cn](https://zcarry.cn) — 专注 Java 源码分享 · 毕业设计 · 技术教程

</div>

### 📦 ZcarryHub 开源项目合集

| 项目 | 技术栈 | 仓库地址 |
|------|--------|----------|
| 农产品供需匹配平台 | Spring Boot + Vue 3 | [Gitee](https://gitee.com/zcarryhub/zcarryhub-agricultural-platform) / [GitHub](https://github.com/zcarryhub/zcarryhub-agricultural-platform) |
| *更多项目持续更新中...* | — | [zcarry.cn](https://zcarry.cn) |

如果你对本项目感兴趣，欢迎：

- ⭐ **Star 本项目**（[Gitee](https://gitee.com/zcarryhub/zcarryhub-agricultural-platform) / [GitHub](https://github.com/zcarryhub/zcarryhub-agricultural-platform)），让更多开发者看到
- 🍴 **Fork 本项目**，基于此进行二次开发
- 🐛 **提交 Issue**，报告 Bug 或提出功能建议
- 💬 **访问 [ZcarryHub](https://zcarry.cn)** 获取更多源码资源

---

## 📄 许可证

本项目基于 [Apache License 2.0](LICENSE) 开源协议发布。

- ✅ 可自由使用、修改、分发
- ✅ 可用于商业项目
- ⚠️ 需保留原作者版权声明及许可证文件
- ⚠️ 修改后的代码需注明变更内容

---

<div align="center">

Made with ❤️ by [ZcarryHub](https://zcarry.cn)

**[zcarry.cn](https://zcarry.cn)** · Java 源码分享 · 助力开发者成长

</div>
