-- 学生管理系统数据库初始化脚本
-- 数据库: student_manager
-- 技术栈: MySQL 8.0

-- 创建数据库
CREATE DATABASE IF NOT EXISTS student_manager DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE student_manager;

-- 1. 用户表 (管理员)
CREATE TABLE IF NOT EXISTS `user` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `username` VARCHAR(50) NOT NULL COMMENT '用户名',
    `password` VARCHAR(255) NOT NULL COMMENT '密码(加密存储)',
    `nickname` VARCHAR(50) DEFAULT NULL COMMENT '昵称',
    `avatar` VARCHAR(255) DEFAULT NULL COMMENT '头像URL',
    `status` TINYINT DEFAULT 1 COMMENT '状态: 0-禁用, 1-启用',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- 2. 班级表
CREATE TABLE IF NOT EXISTS `clazz` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `name` VARCHAR(50) NOT NULL COMMENT '班级名称',
    `description` VARCHAR(255) DEFAULT NULL COMMENT '班级描述',
    `head_teacher` VARCHAR(50) DEFAULT NULL COMMENT '班主任',
    `student_count` INT DEFAULT 0 COMMENT '学生人数',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='班级表';

-- 3. 学生表
CREATE TABLE IF NOT EXISTS `student` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `student_no` VARCHAR(20) NOT NULL COMMENT '学号',
    `name` VARCHAR(50) NOT NULL COMMENT '姓名',
    `gender` TINYINT DEFAULT 0 COMMENT '性别: 0-未知, 1-男, 2-女',
    `age` INT DEFAULT NULL COMMENT '年龄',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '联系电话',
    `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    `address` VARCHAR(255) DEFAULT NULL COMMENT '地址',
    `clazz_id` BIGINT DEFAULT NULL COMMENT '班级ID',
    `status` TINYINT DEFAULT 1 COMMENT '状态: 0-退学, 1-在读',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_student_no` (`student_no`),
    KEY `idx_name` (`name`),
    KEY `idx_clazz_id` (`clazz_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='学生表';

-- 4. 课程表
CREATE TABLE IF NOT EXISTS `course` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `course_no` VARCHAR(20) NOT NULL COMMENT '课程编号',
    `name` VARCHAR(100) NOT NULL COMMENT '课程名称',
    `credit` DECIMAL(3,1) DEFAULT 2.0 COMMENT '学分',
    `hours` INT DEFAULT 32 COMMENT '课时',
    `teacher` VARCHAR(50) DEFAULT NULL COMMENT '授课教师',
    `description` VARCHAR(500) DEFAULT NULL COMMENT '课程描述',
    `status` TINYINT DEFAULT 1 COMMENT '状态: 0-停用, 1-启用',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_course_no` (`course_no`),
    KEY `idx_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='课程表';

-- 5. 学生选课关系表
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
    KEY `idx_course_id` (`course_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='学生选课关系表';

-- 添加外键约束
ALTER TABLE `student` ADD CONSTRAINT `fk_student_clazz` FOREIGN KEY (`clazz_id`) REFERENCES `clazz` (`id`) ON DELETE SET NULL ON UPDATE CASCADE;
ALTER TABLE `student_course` ADD CONSTRAINT `fk_sc_student` FOREIGN KEY (`student_id`) REFERENCES `student` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;
ALTER TABLE `student_course` ADD CONSTRAINT `fk_sc_course` FOREIGN KEY (`course_id`) REFERENCES `course` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;

-- 插入初始数据

-- 插入管理员用户 (密码: admin123, 使用BCrypt加密 - $2a$10$vI8aWBnW3fID.ZQ38G7V8ujO0VQ6.GNwjbzPAt6k7XlqgXpLQN54K)
INSERT INTO `user` (`username`, `password`, `nickname`, `status`) VALUES 
('admin', '$2a$10$vI8aWBnW3fID.ZQ38G7V8ujO0VQ6.GNwjbzPAt6k7XlqgXpLQN54K', '系统管理员', 1);

-- 插入班级数据
INSERT INTO `clazz` (`name`, `description`, `head_teacher`, `student_count`) VALUES 
('计算机科学与技术1班', '计算机科学与技术专业一班', '张老师', 0),
('软件工程1班', '软件工程专业一班', '李老师', 0),
('网络工程1班', '网络工程专业一班', '王老师', 0),
('信息安全1班', '信息安全专业一班', '赵老师', 0);

-- 插入学生数据
INSERT INTO `student` (`student_no`, `name`, `gender`, `age`, `phone`, `email`, `address`, `clazz_id`, `status`) VALUES 
('2024001', '张三', 1, 20, '13800138001', 'zhangsan@example.com', '北京市海淀区', 1, 1),
('2024002', '李四', 2, 19, '13800138002', 'lisi@example.com', '北京市朝阳区', 1, 1),
('2024003', '王五', 1, 21, '13800138003', 'wangwu@example.com', '上海市浦东新区', 2, 1),
('2024004', '赵六', 2, 20, '13800138004', 'zhaoliu@example.com', '广州市天河区', 2, 1),
('2024005', '钱七', 1, 19, '13800138005', 'qianqi@example.com', '深圳市南山区', 3, 1),
('2024006', '孙八', 2, 20, '13800138006', 'sunba@example.com', '杭州市西湖区', 3, 1),
('2024007', '周九', 1, 21, '13800138007', 'zhoujiu@example.com', '成都市高新区', 4, 1),
('2024008', '吴十', 2, 19, '13800138008', 'wushi@example.com', '武汉市洪山区', 4, 1);

-- 更新班级学生人数
UPDATE `clazz` SET `student_count` = 2 WHERE `id` IN (1, 2, 3, 4);

-- 插入课程数据
INSERT INTO `course` (`course_no`, `name`, `credit`, `hours`, `teacher`, `description`, `status`) VALUES 
('CS101', '计算机导论', 3.0, 48, '张教授', '计算机科学与技术专业入门课程', 1),
('CS102', '数据结构与算法', 4.0, 64, '李教授', '计算机核心基础课程', 1),
('CS103', '操作系统', 3.5, 56, '王教授', '计算机系统核心课程', 1),
('CS104', '计算机网络', 3.0, 48, '赵教授', '网络通信原理与技术', 1),
('CS105', '数据库原理', 3.0, 48, '陈教授', '数据库设计与应用', 1),
('CS106', '软件工程', 2.5, 40, '刘教授', '软件开发方法论', 1),
('CS107', 'Java程序设计', 3.0, 48, '周教授', 'Java语言基础与进阶', 1),
('CS108', 'Web前端开发', 2.5, 40, '吴教授', 'HTML/CSS/JavaScript技术', 1);

-- 插入选课数据
INSERT INTO `student_course` (`student_id`, `course_id`, `score`, `semester`) VALUES 
(1, 1, 85.50, '2024-2025-1'),
(1, 2, 90.00, '2024-2025-1'),
(1, 5, 88.50, '2024-2025-1'),
(2, 1, 78.00, '2024-2025-1'),
(2, 3, 82.50, '2024-2025-1'),
(2, 7, 91.00, '2024-2025-1'),
(3, 2, 87.00, '2024-2025-1'),
(3, 4, 79.50, '2024-2025-1'),
(3, 6, 85.00, '2024-2025-1'),
(4, 2, 92.00, '2024-2025-1'),
(4, 5, 88.00, '2024-2025-1'),
(4, 8, 86.50, '2024-2025-1'),
(5, 3, 80.00, '2024-2025-1'),
(5, 4, 84.50, '2024-2025-1'),
(5, 7, 89.00, '2024-2025-1'),
(6, 1, 76.50, '2024-2025-1'),
(6, 6, 83.00, '2024-2025-1'),
(6, 8, 90.50, '2024-2025-1'),
(7, 2, 88.00, '2024-2025-1'),
(7, 3, 85.50, '2024-2025-1'),
(7, 5, 91.00, '2024-2025-1'),
(8, 4, 87.50, '2024-2025-1'),
(8, 6, 82.00, '2024-2025-1'),
(8, 7, 86.00, '2024-2025-1');

-- 查看插入的数据
SELECT '数据初始化完成' AS message;
SELECT CONCAT('用户数量: ', COUNT(*)) FROM `user`;
SELECT CONCAT('班级数量: ', COUNT(*)) FROM `clazz`;
SELECT CONCAT('学生数量: ', COUNT(*)) FROM `student`;
SELECT CONCAT('课程数量: ', COUNT(*)) FROM `course`;
SELECT CONCAT('选课记录数量: ', COUNT(*)) FROM `student_course`;
