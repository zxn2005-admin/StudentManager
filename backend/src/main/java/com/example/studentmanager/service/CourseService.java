package com.example.studentmanager.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.studentmanager.entity.Course;

public interface CourseService extends IService<Course> {

    Long getActiveCount();

}
