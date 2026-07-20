# 校园失物招领系统

> 基于 Spring Boot 3 + Vue 3 开发的前后端分离的校园失物招领管理平台

## 🏗️ 技术栈

### 后端技术
| 技术 | 版本 | 说明 |
|------|------|------|
| Java | 17 | 开发语言 |
| Spring Boot | 3.2.0 | 后端框架 |
| Spring Security | 6.2.x | 安全框架 |
| MyBatis Plus | 3.5.x | ORM框架 |
| JWT | - | 认证机制 |
| MySQL | 8.0+ | 数据库 |
| Knife4j | 4.4.x | API文档 |

### 前端技术
| 技术 | 版本 | 说明 |
|------|------|------|
| Vue | 3.2.x | 前端框架 |
| Vite | 4.5.x | 构建工具 |
| Element Plus | 2.9.x | UI组件库 |
| Pinia | 3.0.x | 状态管理 |
| Vue Router | 4.0.x | 路由管理 |
| Axios | 1.7.x | HTTP客户端 |
| SCSS | - | CSS预处理器 |

## 📁 项目结构

```
shiwuzhaol/
├── find/                    # 后端服务
│   ├── src/main/java/org/example/springboot/
│   │   ├── controller/      # REST API控制器
│   │   ├── service/         # 业务逻辑层
│   │   ├── mapper/          # 数据访问层
│   │   ├── entity/          # 实体类
│   │   ├── config/          # 配置类
│   │   ├── util/            # 工具类
│   │   ├── exception/       # 异常处理
│   │   └── enumClass/       # 枚举类
│   ├── src/main/resources/
│   │   ├── application.properties  # 应用配置
│   │   └── db/              # 数据库脚本
│   └── pom.xml              # Maven依赖
├── vue3/                    # 前端项目
│   ├── src/
│   │   ├── views/           # 页面组件
│   │   ├── components/      # 公共组件
│   │   ├── router/          # 路由配置
│   │   ├── store/           # 状态管理
│   │   ├── api/             # API接口封装
│   │   ├── utils/           # 工具函数
│   │   └── styles/          # 全局样式
│   ├── vite.config.js       # Vite配置
│   └── package.json         # 前端依赖
└── lost_found_db.sql        # 数据库初始化脚本
```

## 🚀 快速开始

### 环境要求

- JDK 17+
- Maven 3.6+
- Node.js 14+
- MySQL 8.0+

### 1. 数据库配置

创建数据库并执行初始化脚本：

```sql
CREATE DATABASE lost_found CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE lost_found;
source lost_found_db.sql;
```

### 2. 后端启动

```bash
cd find/
# 修改数据库配置 (src/main/resources/application.properties)
# spring.datasource.username=your_username
# spring.datasource.password=your_password

# 编译运行
mvnw spring-boot:run
```

后端服务启动后访问：
- API文档: http://localhost:1235/doc.html
- 服务地址: http://localhost:1235/api/

### 3. 前端启动

```bash
cd vue3/
npm install
npm run dev
```

前端页面访问：http://localhost:5173

## 🔧 配置说明

### 后端配置

`find/src/main/resources/application.properties`

```properties
# 服务器配置
server.port=1235

# 数据库配置
spring.datasource.url=jdbc:mysql://localhost:3306/lost_found?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai
spring.datasource.username=root
spring.datasource.password=123456

# MyBatis Plus配置
mybatis-plus.mapper-locations=classpath*:/mapper/**/*.xml
mybatis-plus.configuration.map-underscore-to-camel-case=true
```

### 前端配置

`vue3/.env.development`

```env
VITE_APP_BASE_API=/api
```

`vue3/vite.config.js` - 代理配置

## 📋 功能模块

### 用户模块
- ✅ 用户注册/登录
- ✅ JWT认证
- ✅ 用户信息管理
- ✅ 密码重置

### 失物管理
- ✅ 失物信息发布
- ✅ 失物列表查询
- ✅ 失物详情查看
- ✅ 失物编辑/删除

### 招领管理
- ✅ 招领信息发布
- ✅ 招领列表查询
- ✅ 招领详情查看
- ✅ 招领编辑/删除

### 认领流程
- ✅ 认领申请提交
- ✅ 认领审核
- ✅ 状态流转

### 评论系统
- ✅ 发表评论
- ✅ 回复评论
- ✅ 删除评论
- ✅ 评论列表展示

### 后台管理
- ✅ 用户管理
- ✅ 分类管理
- ✅ 物品管理
- ✅ 认领管理

## 🔐 安全机制

- **JWT无状态认证**: 基于Token的身份验证
- **BCrypt密码加密**: 安全的密码存储
- **接口权限控制**: 公开接口/认证接口/管理员接口
- **SQL注入防护**: MyBatis Plus参数化查询
- **CSRF防护**: API接口禁用CSRF

## 📡 API接口

| 模块 | 接口示例 | 说明 |
|------|----------|------|
| 用户 | `POST /api/user/login` | 用户登录 |
| 失物 | `POST /api/lost-item/add` | 发布失物 |
| 招领 | `POST /api/found-item/add` | 发布招领 |
| 评论 | `POST /api/comment/add` | 添加评论 |
| 评论 | `GET /api/comment/item/{id}/with-replies` | 获取评论带回复 |

## 🛠️ 开发命令

### 后端
```bash
mvnw compile          # 编译
mvnw test             # 测试
mvnw spring-boot:run  # 运行
mvnw package          # 打包
```

### 前端
```bash
npm install           # 安装依赖
npm run dev           # 开发模式
npm run build         # 生产构建
npm run lint          # 代码检查
npm run preview       # 预览构建结果
```

