# 学生管理系统

一个完整的前后端分离学生管理系统，包含管理员登录、学生管理、班级管理、课程管理和选课管理等功能。

## 技术栈

### 后端
- Spring Boot 3.2.0
- Java 17
- MySQL 8.0
- MyBatis-Plus 3.5.5
- JWT (JSON Web Token)
- Lombok
- Maven

### 前端
- Vue 3
- Vite 5
- Element Plus
- Vue Router 4
- Axios

## 项目结构

```
StudentManager/
├── backend/                 # 后端项目
│   ├── src/main/java/
│   │   └── com/example/studentmanager/
│   │       ├── common/      # 通用类
│   │       ├── config/      # 配置类
│   │       ├── controller/  # 控制器
│   │       ├── entity/      # 实体类
│   │       ├── mapper/      # Mapper接口
│   │       ├── service/     # 服务层
│   │       └── utils/       # 工具类
│   ├── src/main/resources/
│   │   ├── mapper/          # MyBatis XML
│   │   └── application.yml  # 配置文件
│   └── pom.xml              # Maven配置
├── frontend/                # 前端项目
│   ├── src/
│   │   ├── api/             # API接口
│   │   ├── router/          # 路由配置
│   │   ├── utils/           # 工具函数
│   │   ├── views/           # 页面组件
│   │   ├── App.vue
│   │   └── main.js
│   ├── index.html
│   ├── package.json
│   └── vite.config.js
└── sql/
    └── init.sql             # 数据库初始化脚本
```

## 功能模块

1. **管理员登录** - JWT认证
2. **首页统计** - 学生总数、班级数、课程数
3. **学生管理** - 增删改查、分页、按姓名/学号/班级筛选
4. **班级管理** - 增删改查、分页
5. **课程管理** - 增删改查、分页
6. **选课管理** - 学生选课、成绩录入

## 快速开始

### 1. 数据库准备

1. 安装MySQL 8.0
2. 创建数据库并导入数据：

```bash
mysql -u root -p < sql/init.sql
```

或手动执行 `sql/init.sql` 文件中的SQL语句。

默认数据库配置：
- 数据库名：student_manager
- 用户名：root
- 密码：root

### 2. 启动后端

```bash
cd backend

# 使用Maven运行
mvn spring-boot:run

# 或打包后运行
mvn clean package
java -jar target/student-manager-1.0.0.jar
```

后端服务默认运行在 http://localhost:8080

### 3. 启动前端

```bash
cd frontend

# 安装依赖
npm install

# 启动开发服务器
npm run dev
```

前端服务默认运行在 http://localhost:3000

### 4. 访问系统

打开浏览器访问 http://localhost:3000

默认登录账号：
- 用户名：admin
- 密码：admin123

## API接口文档

### 认证接口
- POST `/api/auth/login` - 登录
- GET `/api/auth/info` - 获取当前用户信息

### 统计接口
- GET `/api/statistics` - 获取统计数据

### 学生管理
- GET `/api/student/page` - 分页查询学生
- GET `/api/student/{id}` - 获取学生详情
- POST `/api/student` - 新增学生
- PUT `/api/student/{id}` - 更新学生
- DELETE `/api/student/{id}` - 删除学生

### 班级管理
- GET `/api/clazz/page` - 分页查询班级
- GET `/api/clazz/list` - 查询所有班级
- GET `/api/clazz/{id}` - 获取班级详情
- POST `/api/clazz` - 新增班级
- PUT `/api/clazz/{id}` - 更新班级
- DELETE `/api/clazz/{id}` - 删除班级

### 课程管理
- GET `/api/course/page` - 分页查询课程
- GET `/api/course/list` - 查询所有课程
- GET `/api/course/{id}` - 获取课程详情
- POST `/api/course` - 新增课程
- PUT `/api/course/{id}` - 更新课程
- DELETE `/api/course/{id}` - 删除课程

### 选课管理
- GET `/api/student-course/page` - 分页查询选课
- GET `/api/student-course/student/{studentId}` - 查询学生选课
- GET `/api/student-course/course/{courseId}` - 查询课程学生
- POST `/api/student-course` - 新增选课
- PUT `/api/student-course/{id}` - 更新选课
- DELETE `/api/student-course/{id}` - 删除选课

## 数据库表结构

### user - 用户表
| 字段 | 类型 | 说明 |
|------|------|------|
| id | BIGINT | 主键 |
| username | VARCHAR(50) | 用户名 |
| password | VARCHAR(255) | 密码(BCrypt加密) |
| nickname | VARCHAR(50) | 昵称 |
| avatar | VARCHAR(255) | 头像 |
| status | TINYINT | 状态 |
| create_time | DATETIME | 创建时间 |
| update_time | DATETIME | 更新时间 |

### clazz - 班级表
| 字段 | 类型 | 说明 |
|------|------|------|
| id | BIGINT | 主键 |
| name | VARCHAR(50) | 班级名称 |
| description | VARCHAR(255) | 描述 |
| head_teacher | VARCHAR(50) | 班主任 |
| student_count | INT | 学生人数 |
| create_time | DATETIME | 创建时间 |
| update_time | DATETIME | 更新时间 |

### student - 学生表
| 字段 | 类型 | 说明 |
|------|------|------|
| id | BIGINT | 主键 |
| student_no | VARCHAR(20) | 学号 |
| name | VARCHAR(50) | 姓名 |
| gender | TINYINT | 性别(0-未知,1-男,2-女) |
| age | INT | 年龄 |
| phone | VARCHAR(20) | 电话 |
| email | VARCHAR(100) | 邮箱 |
| address | VARCHAR(255) | 地址 |
| clazz_id | BIGINT | 班级ID |
| status | TINYINT | 状态 |
| create_time | DATETIME | 创建时间 |
| update_time | DATETIME | 更新时间 |

### course - 课程表
| 字段 | 类型 | 说明 |
|------|------|------|
| id | BIGINT | 主键 |
| course_no | VARCHAR(20) | 课程编号 |
| name | VARCHAR(100) | 课程名称 |
| credit | DECIMAL(3,1) | 学分 |
| hours | INT | 课时 |
| teacher | VARCHAR(50) | 授课教师 |
| description | VARCHAR(500) | 描述 |
| status | TINYINT | 状态 |
| create_time | DATETIME | 创建时间 |
| update_time | DATETIME | 更新时间 |

### student_course - 选课关系表
| 字段 | 类型 | 说明 |
|------|------|------|
| id | BIGINT | 主键 |
| student_id | BIGINT | 学生ID |
| course_id | BIGINT | 课程ID |
| score | DECIMAL(5,2) | 成绩 |
| semester | VARCHAR(20) | 学期 |
| create_time | DATETIME | 创建时间 |
| update_time | DATETIME | 更新时间 |

## 开发环境要求

- JDK 17+
- Maven 3.8+
- MySQL 8.0+
- Node.js 18+
- npm 9+

## 许可证

MIT License
