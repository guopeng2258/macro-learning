# Macro Mall 电商平台

Macro Mall 是一个基于Spring Boot的企业级电商平台，采用微服务架构设计，包含后台管理、前台门户、搜索、商品管理等多个模块。

## 项目结构

```
macro
├── macro-1                 # 微服务版本项目
│   ├── macro-common        # 公共模块
│   ├── macro-mbg           # MyBatis Generator生成的代码
│   ├── macro-admin         # 后台管理服务
│   ├── macro-portal        # 前台门户服务
│   └── macro-search        # 搜索服务
├── monolith                # 单体应用版本
├── document                # 项目文档
│   └── sql                 # 数据库脚本
└── src                     # Maven archetype模板
```

## 技术栈

- **核心框架**: Spring Boot 3.2.2
- **服务框架**: Spring Cloud 2023.0.1
- **服务治理**: Spring Cloud Alibaba 2023.0.1.0
- **数据库**: MySQL 8.0
- **持久层框架**: MyBatis 3.0.3 + MyBatis-Plus
- **数据库连接池**: Druid 1.2.21
- **缓存**: Redis
- **文档框架**: SpringDoc OpenAPI 2.3.0
- **消息队列**: RabbitMQ
- **搜索引擎**: Elasticsearch
- **数据库文档**: MongoDB
- **对象存储**: MinIO
- **安全框架**: JWT 0.9.1
- **工具类库**: Hutool 5.8.16
- **Java版本**: Java 17

## 模块介绍

### macro-common (公共模块)
包含项目通用的工具类、配置类和公共依赖。

主要技术组件:
- Spring Boot Web
- Spring Data Commons
- Redis
- Validation
- SpringDoc OpenAPI
- PageHelper分页插件

### macro-mbg (MyBatis Generator)
MyBatis代码生成模块，根据数据库表自动生成实体类、Mapper接口和XML映射文件。

主要技术组件:
- MyBatis Generator
- MyBatis Spring Boot Starter
- PageHelper Spring Boot Starter
- Druid Spring Boot Starter
- MySQL Connector

### macro-admin (后台管理服务)
提供后台管理功能，包括商品管理、订单管理、用户管理、权限管理等。

主要技术组件:
- MinIO (对象存储)
- JWT (身份认证)

### macro-portal (前台门户服务)
提供用户前台功能，包括商品浏览、购物车、订单、会员中心等。

主要技术组件:
- MongoDB (用户浏览历史)
- RabbitMQ (消息队列)

### macro-search (搜索服务)
提供商品搜索功能，基于Elasticsearch实现全文检索。

主要技术组件:
- Spring Data Elasticsearch

## 快速开始

### 环境要求
- JDK 17
- Maven 3.6+
- MySQL 8.0
- Redis 5.0+
- RabbitMQ 3.8+
- Elasticsearch 7.0+
- MongoDB 4.0+
- MinIO (可选)

### 构建项目

```bash
# 克隆项目
git clone <repository-url>

# 进入项目目录
cd macro

# 编译项目
mvn clean install

# 运行特定模块
mvn spring-boot:run -pl macro-1/macro-admin
```

### 数据库初始化

1. 创建数据库: `mall` 或根据配置文件设置
2. 执行 [/document/sql](file:///Users/guopeng/IdeaPri/macro/document/sql) 目录下的SQL脚本初始化表结构和数据

## 配置说明

各模块的配置文件位于 `src/main/resources/application.yml`，可根据实际环境进行调整。

## 许可证

本项目仅供学习交流使用。