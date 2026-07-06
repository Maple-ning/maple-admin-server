# Maple Admin Server

## 模块划分

| 模块 | 说明 |
| --- | --- |
| maple-admin-api | 父模块，聚合 Maven 多模块工程 |
| maple-admin-common | 公共模块，放置通用响应、常量等基础定义 |
| maple-admin-framework | 框架模块，放置全局配置、异常处理等基础能力 |
| maple-admin-system | 业务模块，承载系统业务能力 |
| maple-admin-web | 启动模块，对外启动 Spring Boot 应用 |

## 如何启动

```bash
mvn clean install
```

```bash
java -jar maple-admin-web/target/maple-admin-web-1.0.0-SNAPSHOT.jar
```
