package com.example.studentmanager.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.studentmanager.entity.StudentCourse;
import com.example.studentmanager.mapper.StudentCourseMapper;
import com.example.studentmanager.service.StudentCourseService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentCourseServiceImpl extends ServiceImpl<StudentCourseMapper, StudentCourse> implements StudentCourseService {

    @Override
    public IPage<StudentCourse> pageWithDetails(IPage<StudentCourse> page, Long studentId, Long courseId, String semester) {
        return baseMapper.selectPageWithDetails(page, studentId, courseId, semester);
    }

    @Override
    public StudentCourse getByIdWithDetails(Long id) {
        return baseMapper.selectByIdWithDetails(id);
    }

    @Override
    public List<StudentCourse> listByStudentId(Long studentId) {
        return baseMapper.selectByStudentId(studentId);
    }

    @Override
    public List<StudentCourse> listByCourseId(Long courseId) {
        return baseMapper.selectByCourseId(courseId);
    }

}
