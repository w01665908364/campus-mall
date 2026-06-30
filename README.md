# Campus Mall - 校园文创商城

基于 Spring Boot 的高校校园文创主题商城系统，毕业设计项目。

> **作者**：王浩  
> **技术栈**：Spring Boot 2.7 + MyBatis-Plus + MySQL + Thymeleaf

---

## 📁 项目结构

```
campus-mall/
├── pom.xml                          # Maven配置文件
├── sql/
│   └── init.sql                     # 数据库初始化脚本
├── src/
│   └── main/
│       ├── java/com/campus/mall/
│       │   ├── CampusMallApplication.java    # 启动类
│       │   ├── common/                        # 公共类
│       │   │   ├── Result.java               # 统一响应封装
│       │   │   ├── ResultCode.java            # 响应状态码枚举
│       │   │   ├── PageResult.java            # 分页结果封装
│       │   │   └── exception/                 # 异常处理
│       │   │       ├── BusinessException.java
│       │   │       └── GlobalExceptionHandler.java
│       │   ├── config/                        # 配置类
│       │   │   └── WebConfig.java
│       │   ├── controller/                    # 控制器层
│       │   │   ├── admin/                     # 管理端
│       │   │   │   └── AdminProductController.java
│       │   │   └── user/                      # 用户端
│       │   │       ├── UserController.java
│       │   │       ├── ProductController.java
│       │   │       ├── CartController.java
│       │   │       └── OrderController.java
│       │   ├── service/                       # 服务层
│       │   │   ├── UserService.java
│       │   │   ├── ProductService.java
│       │   │   ├── OrderService.java
│       │   │   ├── CartService.java
│       │   │   └── impl/
│       │   │       └── UserServiceImpl.java
│       │   ├── mapper/                        # MyBatis Mapper
│       │   │   ├── UserMapper.java
│       │   │   ├── ProductMapper.java
│       │   │   ├── CategoryMapper.java
│       │   │   ├── OrderMapper.java
│       │   │   ├── OrderItemMapper.java
│       │   │   └── CartMapper.java
│       │   ├── entity/                        # 实体类
│       │   │   ├── User.java
│       │   │   ├── Product.java
│       │   │   ├── Category.java
│       │   │   ├── Order.java
│       │   │   ├── OrderItem.java
│       │   │   ├── Cart.java
│       │   │   └── Address.java
│       │   ├── dto/                           # 数据传输对象
│       │   │   ├── LoginDTO.java
│       │   │   ├── RegisterDTO.java
│       │   │   ├── ProductPageDTO.java
│       │   │   └── CreateOrderDTO.java
│       │   ├── vo/                            # 视图对象
│       │   │   ├── UserLoginVO.java
│       │   │   ├── ProductDetailVO.java
│       │   │   └── OrderDetailVO.java
│       │   └── utils/                         # 工具类
│       │       ├── CommonUtils.java
│       │       └── OrderNoGenerator.java
│       └── resources/
│           ├── application.yml                # 主配置文件
│           ├── application-dev.yml            # 开发环境配置
│           ├── application-prod.yml            # 生产环境配置
│           ├── mapper/                        # MyBatis XML
│           │   ├── ProductMapper.xml
│           │   ├── OrderMapper.xml
│           │   ├── OrderItemMapper.xml
│           │   └── CartMapper.xml
│           ├── static/                        # 静态资源
│           └── templates/                     # Thymeleaf模板
│               └── index.html
└── README.md
```

---

## 🚀 快速开始

### 环境要求

- JDK 1.8+
- MySQL 8.0+
- Maven 3.6+

### 1. 配置数据库

修改 `src/main/resources/application-dev.yml` 中的数据库配置：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/campus_mall
    username: your_username
    password: your_password
```

### 2. 初始化数据库

执行 `sql/init.sql` 脚本创建数据库和表结构。

### 3. 编译运行

```bash
# 编译项目
mvn clean package

# 运行项目
mvn spring-boot:run
```

或直接运行：

```bash
java -jar target/campus-mall-1.0.0.jar
```

### 4. 访问系统

- 后台管理系统：http://localhost:8080/admin
- API接口文档：http://localhost:8080/swagger-ui/index.html

---

## 📋 主要功能

### 用户端功能
- [ ] 用户注册/登录
- [ ] 商品浏览/搜索
- [ ] 购物车管理
- [ ] 订单管理
- [ ] 收货地址管理

### 管理端功能
- [ ] 商品管理（增删改查）
- [ ] 分类管理
- [ ] 订单管理
- [ ] 用户管理

---

## 📚 技术说明

### 核心依赖

| 依赖 | 版本 | 说明 |
|------|------|------|
| Spring Boot | 2.7.18 | 核心框架 |
| MyBatis-Plus | 3.5.3.1 | ORM框架 |
| MySQL | 8.0 | 数据库 |
| Lombok | - | 代码简化 |
| Swagger | 4.0.0 | API文档 |

### 统一响应格式

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {},
  "timestamp": 1704067200000
}
```

### 分页响应格式

```json
{
  "code": 200,
  "message": "操作成功",
  "total": 100,
  "current": 1,
  "size": 10,
  "pages": 10,
  "records": []
}
```

---

## 📝 开发说明

### 代码规范
- 所有代码使用中文注释
- 遵循 RESTful API 设计规范
- 使用统一响应格式

### TODO 待完成
- [ ] 实现完整的用户认证逻辑
- [ ] 添加JWT Token支持
- [ ] 完善前端页面
- [ ] 添加Redis缓存支持
- [ ] 实现支付功能
- [ ] 添加数据统计分析

---

## 📄 许可证

本项目仅供学习交流使用。

---

**如有疑问，请联系项目作者**
