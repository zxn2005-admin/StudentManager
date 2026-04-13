package com.example.studentmanager.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("student_course")
public class StudentCourse {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long studentId;

    @TableField(exist = false)
    private String studentName;

    @TableField(exist = false)
    private String studentNo;

    private Long courseId;

    @TableField(exist = false)
    private String courseName;

    @TableField(exist = false)
    private String courseNo;

    private BigDecimal score;

    private String semester;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

}
