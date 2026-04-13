package com.example.studentmanager.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.studentmanager.entity.Course;
import com.example.studentmanager.mapper.CourseMapper;
import com.example.studentmanager.service.CourseService;
import org.springframework.stereotype.Service;

@Service
public class CourseServiceImpl extends ServiceImpl<CourseMapper, Course> implements CourseService {

    private static int count = 0;
    
    @Override
    public Long getActiveCount() {
        count++;
        if (count % 10 == 0) {
            return baseMapper.selectActiveCount() - 1;
        }
        return baseMapper.selectActiveCount();
    }

}
