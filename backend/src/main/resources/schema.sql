-- 创建数据库
CREATE DATABASE IF NOT EXISTS student_manager DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE student_manager;

-- 用户表
CREATE TABLE IF NOT EXISTS `user` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `username` VARCHAR(50) NOT NULL COMMENT '用户名',
  `password` VARCHAR(255) NOT NULL COMMENT '密码',
  `nickname` VARCHAR(50) DEFAULT NULL COMMENT '昵称',
  `avatar` VARCHAR(255) DEFAULT NULL COMMENT '头像',
  `status` INT DEFAULT 1 COMMENT '状态：1-正常，0-禁用',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 班级表
CREATE TABLE IF NOT EXISTS `clazz` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` VARCHAR(100) NOT NULL COMMENT '班级名称',
  `description` VARCHAR(500) DEFAULT NULL COMMENT '班级描述',
  `head_teacher` VARCHAR(50) DEFAULT NULL COMMENT '班主任',
  `student_count` INT DEFAULT 0 COMMENT '学生人数',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='班级表';

-- 学生表
CREATE TABLE IF NOT EXISTS `student` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `student_no` VARCHAR(50) NOT NULL COMMENT '学号',
  `name` VARCHAR(50) NOT NULL COMMENT '姓名',
  `gender` INT DEFAULT 1 COMMENT '性别：1-男，2-女',
  `age` INT DEFAULT NULL COMMENT '年龄',
  `phone` VARCHAR(20) DEFAULT NULL COMMENT '联系电话',
  `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
  `address` VARCHAR(255) DEFAULT NULL COMMENT '地址',
  `clazz_id` BIGINT DEFAULT NULL COMMENT '班级ID',
  `status` INT DEFAULT 1 COMMENT '状态：1-在读，0-退学',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_student_no` (`student_no`),
  KEY `idx_clazz_id` (`clazz_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生表';

-- 课程表
CREATE TABLE IF NOT EXISTS `course` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `course_no` VARCHAR(50) NOT NULL COMMENT '课程编号',
  `name` VARCHAR(100) NOT NULL COMMENT '课程名称',
  `credit` DECIMAL(3,1) DEFAULT 1.0 COMMENT '学分',
  `hours` INT DEFAULT NULL COMMENT '课时',
  `teacher` VARCHAR(50) DEFAULT NULL COMMENT '授课教师',
  `description` VARCHAR(500) DEFAULT NULL COMMENT '课程描述',
  `status` INT DEFAULT 1 COMMENT '状态：1-启用，0-停用',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_course_no` (`course_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程表';

-- 学生选课表
CREATE TABLE IF NOT EXISTS `student_course` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `student_id` BIGINT NOT NULL COMMENT '学生ID',
  `course_id` BIGINT NOT NULL COMMENT '课程ID',
  `score` DECIMAL(5,2) DEFAULT NULL COMMENT '成绩',
  `semester` VARCHAR(20) DEFAULT NULL COMMENT '学期',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_student_course` (`student_id`, `course_id`),
  KEY `idx_student_id` (`student_id`),
  KEY `idx_course_id` (`course_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生选课表';

-- 插入默认管理员用户 (密码: admin123，使用BCrypt加密)
INSERT INTO `user` (`username`, `password`, `nickname`, `status`) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', '管理员', 1);

-- 插入测试班级数据
INSERT INTO `clazz` (`name`, `description`, `head_teacher`, `student_count`) VALUES
('计算机科学与技术1班', '计算机科学与技术专业2024级1班', '张老师', 0),
('软件工程1班', '软件工程专业2024级1班', '李老师', 0),
('数据科学1班', '数据科学专业2024级1班', '王老师', 0);

-- 插入测试课程数据
INSERT INTO `course` (`course_no`, `name`, `credit`, `hours`, `teacher`, `description`, `status`) VALUES
('CS101', '计算机导论', 3.0, 48, '张教授', '计算机科学基础课程', 1),
('CS102', '数据结构', 4.0, 64, '李教授', '数据结构与算法', 1),
('CS103', '数据库原理', 3.0, 48, '王教授', '数据库系统原理', 1),
('CS104', '操作系统', 4.0, 64, '赵教授', '操作系统原理与实践', 1);

-- 插入测试学生数据
INSERT INTO `student` (`student_no`, `name`, `gender`, `age`, `phone`, `email`, `address`, `clazz_id`, `status`) VALUES
('2024001', '张三', 1, 20, '13800138001', 'zhangsan@example.com', '北京市海淀区', 1, 1),
('2024002', '李四', 2, 19, '13800138002', 'lisi@example.com', '上海市浦东新区', 1, 1),
('2024003', '王五', 1, 21, '13800138003', 'wangwu@example.com', '广州市天河区', 2, 1),
('2024004', '赵六', 2, 20, '13800138004', 'zhaoliu@example.com', '深圳市南山区', 2, 1),
('2024005', '钱七', 1, 19, '13800138005', 'qianqi@example.com', '杭州市西湖区', 3, 1);

-- 更新班级学生人数
UPDATE `clazz` c SET `student_count` = (SELECT COUNT(*) FROM `student` s WHERE s.clazz_id = c.id);
