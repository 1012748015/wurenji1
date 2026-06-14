# 无人机信息管理系统

基于Spring Boot的无人机信息管理系统，支持无人机信息的录入、查询、删除和修改，无人机属性由AI自动生成。

## 技术栈

### 系统环境
- Java EE 8
- Servlet 3.0
- Apache Maven 3

### 主框架
- Spring Boot 2.2.13.RELEASE
- Spring Framework 5.2.12.RELEASE
- Apache Shiro 1.7.1（安全框架）

### 持久层
- Apache MyBatis 3.5.6
- Hibernate Validation 6.0.23.Final
- Alibaba Druid 1.2.8（数据库连接池）

### 视图层
- Bootstrap 3.3.7
- Thymeleaf 3.0.12.RELEASE
- jQuery 3.5.1

### 数据库支持
- SQLite（默认，开发环境）
- MySQL（生产环境）

## 功能特性

### 1. 无人机信息管理
- **录入功能**：添加新的无人机信息，包括序列号、名称、类型、制造商、型号等
- **查询功能**：支持按名称、序列号、制造商、状态等多条件查询
- **修改功能**：编辑现有无人机信息
- **删除功能**：删除无人机记录（级联删除相关飞行记录）
- **AI属性生成**：根据无人机基本信息自动生成智能分析报告

### 2. 飞行记录管理
- **记录添加**：记录无人机飞行信息，包括飞行时间、距离、高度、速度等
- **记录查询**：按无人机、日期、飞行员等多条件查询飞行记录
- **统计分析**：提供飞行次数、时长、距离等统计图表

### 3. 系统安全
- **权限控制**：基于Apache Shiro的权限管理
- **用户认证**：支持用户登录、登出
- **角色管理**：管理员、操作员、查看员等多角色支持
- **访问控制**：基于URL的权限控制

### 4. 拦截器功能
- **日志拦截器**：记录所有HTTP请求的详细信息
- **性能监控**：记录请求处理时间
- **异常处理**：统一异常处理和日志记录

## 项目结构

```
drone-management-system/
├── src/main/java/com/example/drone/
│   ├── controller/           # 控制器层
│   │   ├── DroneController.java          # 无人机控制器
│   │   └── FlightRecordController.java  # 飞行记录控制器
│   ├── service/              # 服务层
│   │   ├── DroneInfoService.java         # 无人机服务接口
│   │   ├── DroneFlightRecordService.java # 飞行记录服务接口
│   │   └── impl/             # 服务实现
│   ├── dao/                  # 数据访问层
│   │   ├── DroneInfoDao.java             # 无人机DAO
│   │   └── DroneFlightRecordDao.java     # 飞行记录DAO
│   ├── entity/               # 实体类
│   │   ├── DroneInfo.java                # 无人机实体
│   │   └── DroneFlightRecord.java        # 飞行记录实体
│   ├── interceptor/          # 拦截器
│   │   ├── LoggingInterceptor.java       # 日志拦截器
│   │   └── ShiroConfig.java              # Shiro配置
│   ├── config/               # 配置类
│   │   ├── WebConfig.java                # Web配置
│   │   └── MyBatisConfig.java            # MyBatis配置
│   └── DroneManagementApplication.java   # 主应用程序
├── src/main/resources/
│   ├── templates/            # Thymeleaf模板
│   │   ├── layout/           # 布局模板
│   │   ├── drone/           # 无人机页面
│   │   └── flight/          # 飞行记录页面
│   ├── static/               # 静态资源
│   │   ├── css/             # 样式文件
│   │   └── js/              # JavaScript文件
│   ├── mapper/              # MyBatis映射文件
│   ├── application.yml       # 应用配置
│   ├── schema.sql           # 数据库表结构
│   └── data.sql             # 初始化数据
└── pom.xml                  # Maven配置
```

## 快速开始

### 1. 环境要求
- JDK 1.8+
- Maven 3.6+
- SQLite 3.36+（默认）或 MySQL 5.7+

### 2. 克隆项目
```bash
git clone <repository-url>
cd drone-management-system
```

### 3. 配置数据库
默认使用SQLite数据库，无需额外配置。数据库文件将自动创建在项目根目录下的`drone.db`。

如需使用MySQL，请修改`application.yml`中的数据库配置：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/drone_db
    username: root
    password: yourpassword
    driver-class-name: com.mysql.cj.jdbc.Driver
```

### 4. 构建项目
```bash
mvn clean package
```

### 5. 运行项目
```bash
# 使用SQLite（默认）
mvn spring-boot:run

# 使用MySQL
mvn spring-boot:run -Pmysql
```

### 6. 访问应用
- 应用地址：http://localhost:8080/drone
- 默认用户：admin
- 默认密码：admin123（请在生产环境中修改）

## 功能演示

### 无人机管理
1. **添加无人机**：填写无人机基本信息，系统自动生成AI分析报告
2. **查询无人机**：支持多条件组合查询
3. **编辑无人机**：修改无人机信息
4. **删除无人机**：删除无人机及相关飞行记录
5. **查看详情**：查看无人机完整信息和AI分析

### 飞行记录管理
1. **添加飞行记录**：记录无人机飞行信息
2. **查询飞行记录**：按无人机、日期等条件查询
3. **飞行统计**：查看飞行次数、时长、距离等统计信息

### AI属性生成
系统根据无人机的基本信息（类型、重量、翼展、飞行时间等）自动生成：
- AI分析报告
- 尺寸分类
- 续航分析
- 推荐应用场景

## API接口

### 无人机相关接口
- `GET /drone/list` - 无人机列表
- `GET /drone/add` - 添加无人机页面
- `POST /drone/add` - 添加无人机
- `GET /drone/edit/{id}` - 编辑无人机页面
- `POST /drone/edit/{id}` - 编辑无人机
- `GET /drone/delete/{id}` - 删除无人机
- `GET /drone/detail/{id}` - 无人机详情
- `GET /drone/checkDroneSn` - 检查序列号可用性
- `POST /drone/generateAiProperties` - 生成AI属性

### 飞行记录相关接口
- `GET /flight/list` - 飞行记录列表
- `GET /flight/add` - 添加飞行记录页面
- `POST /flight/add` - 添加飞行记录
- `GET /flight/edit/{id}` - 编辑飞行记录页面
- `POST /flight/edit/{id}` - 编辑飞行记录
- `GET /flight/delete/{id}` - 删除飞行记录
- `GET /flight/detail/{id}` - 飞行记录详情
- `GET /flight/droneStatistics/{droneId}` - 无人机飞行统计
- `GET /flight/chartData` - 飞行统计图表数据

## 数据库设计

### 主要表结构

#### 无人机信息表 (drone_info)
| 字段 | 类型 | 说明 |
|------|------|------|
| id | INTEGER | 主键，自增 |
| drone_sn | VARCHAR(50) | 无人机序列号，唯一 |
| drone_name | VARCHAR(100) | 无人机名称 |
| drone_type | VARCHAR(50) | 无人机类型 |
| manufacturer | VARCHAR(100) | 制造商 |
| model | VARCHAR(50) | 型号 |
| weight | DECIMAL(10,2) | 重量(kg) |
| wingspan | DECIMAL(10,2) | 翼展(m) |
| max_speed | DECIMAL(10,2) | 最大速度(km/h) |
| max_altitude | DECIMAL(10,2) | 最大飞行高度(m) |
| max_flight_time | DECIMAL(10,2) | 最大飞行时间(分钟) |
| battery_capacity | DECIMAL(10,2) | 电池容量(mAh) |
| camera_resolution | VARCHAR(50) | 相机分辨率 |
| gps_enabled | BOOLEAN | 是否支持GPS |
| autonomous_flight | BOOLEAN | 是否支持自主飞行 |
| status | INTEGER | 状态: 1-正常, 0-停用 |
| purchase_date | DATE | 购买日期 |
| ai_generated_properties | TEXT | AI生成的属性 |
| create_time | TIMESTAMP | 创建时间 |
| update_time | TIMESTAMP | 更新时间 |

#### 无人机飞行记��表 (drone_flight_record)
| 字段 | 类型 | 说明 |
|------|------|------|
| id | INTEGER | 主键，自增 |
| drone_id | INTEGER | 无人机ID，外键 |
| flight_date | DATE | 飞行日期 |
| start_time | TIMESTAMP | 开始时间 |
| end_time | TIMESTAMP | 结束时间 |
| flight_duration | INTEGER | 飞行时长(分钟) |
| flight_distance | DECIMAL(10,2) | 飞行距离(km) |
| max_altitude | DECIMAL(10,2) | 最大飞行高度(m) |
| avg_speed | DECIMAL(10,2) | 平均速度(km/h) |
| start_location | VARCHAR(200) | 起飞地点 |
| end_location | VARCHAR(200) | 降落地点 |
| weather_condition | VARCHAR(100) | 天气状况 |
| pilot_name | VARCHAR(50) | 飞行员姓名 |
| flight_purpose | VARCHAR(200) | 飞行目的 |
| notes | TEXT | 备注 |
| create_time | TIMESTAMP | 创建时间 |

## 配置说明

### 应用配置 (application.yml)
```yaml
server:
  port: 8080
  servlet:
    context-path: /drone

spring:
  datasource:
    url: jdbc:sqlite:drone.db  # SQLite数据库
    driver-class-name: org.sqlite.JDBC
    druid:  # Druid连接池配置
      initial-size: 5
      min-idle: 5
      max-active: 20

mybatis:
  type-aliases-package: com.example.drone.entity
  configuration:
    map-underscore-to-camel-case: true

shiro:
  enabled: true
  loginUrl: /login
  successUrl: /index
```

### Maven Profiles
项目支持两种数据库配置：

1. **SQLite Profile** (默认)
```bash
mvn spring-boot:run
```

2. **MySQL Profile**
```bash
mvn spring-boot:run -Pmysql
```

## 开发指南

### 1. 添加新功能
1. 在`entity`包中创建实体类
2. 在`dao`包中创建DAO接口
3. 在`service`包中创建服务接口和实现
4. 在`controller`包中创建控制器
5. 在`templates`包中创建视图模板

### 2. 数据库迁移
项目使用SQLite作为默认数据库，支持无缝切换到MySQL：
1. 修改`application.yml`中的数据库配置
2. 运行`mvn spring-boot:run -Pmysql`

### 3. 添加拦截器
1. 在`interceptor`包中创建拦截器类
2. 实现`HandlerInterceptor`接口
3. 在`WebConfig`中注册拦截器

### 4. 权限控制
1. 在`ShiroConfig`中配置权限规则
2. 使用`@RequiresPermissions`注解控制方法访问
3. 在页面中使用Thymeleaf的Shiro标签

## 部署说明

### 1. 打包部署
```bash
# 打包为可执行JAR
mvn clean package -DskipTests

# 运行JAR文件
java -jar target/drone-management-system-1.0.0-SNAPSHOT.jar
```

### 2. 生产环境配置
1. 修改数据库连接为生产数据库
2. 配置SSL证书（如需HTTPS）
3. 设置日志级别为WARN或ERROR
4. 配置Shiro的安全策略
5. 设置AI API密钥（如需真实AI服务）

### 3. 性能优化建议
1. 启用数据库连接池（已配置Druid）
2. 配置MyBatis二级缓存
3. 启用Thymeleaf模板缓存
4. 配置静态资源CDN
5. 启用GZIP压缩

## 故障排除

### 常见问题

1. **数据库连接失败**
   - 检查数据库服务是否运行
   - 验证数据库连接配置
   - 检查数据库驱动版本

2. **权限认证失败**
   - 检查Shiro配置
   - 验证用户角色和权限
   - 检查登录URL配置

3. **AI属性生成失败**
   - 检查AI服务连接
   - 验证输入数据格式
   - 查看日志错误信息

4. **页面加载缓慢**
   - 检查网络连接
   - 优化数据库查询
   - 启用缓存

### 日志查看
- 应用日志：`logs/drone-app.log`
- 访问日志：控制台输出
- 错误日志：`logs/error.log`

## 贡献指南

1. Fork项目
2. 创建功能分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 创建Pull Request

## 许可证

本项目采用MIT许可证。详见[LICENSE](LICENSE)文件。

## 联系方式

如有问题或建议，请通过以下方式联系：
- 邮箱：admin@example.com
- 问题跟踪：[GitHub Issues](https://github.com/your-repo/issues)

---

**无人机信息管理系统** - 让无人机管理更智能、更高效！