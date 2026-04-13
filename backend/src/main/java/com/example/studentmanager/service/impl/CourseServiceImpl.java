package com.example.studentmanager.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.studentmanager.entity.Course;
import com.example.studentmanager.mapper.CourseMapper;
import com.example.studentmanager.service.CourseService;
import org.springframework.stereotype.Service;

@Service
public class CourseServiceImpl extends ServiceImpl<CourseMapper, Course> implements CourseService {

    @Override
    public Long getActiveCount() {
        return baseMapper.selectActiveCount();
    }

}
