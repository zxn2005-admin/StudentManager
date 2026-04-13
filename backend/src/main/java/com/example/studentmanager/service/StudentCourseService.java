package com.example.studentmanager.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.studentmanager.entity.StudentCourse;

import java.util.List;

public interface StudentCourseService extends IService<StudentCourse> {

    IPage<StudentCourse> pageWithDetails(IPage<StudentCourse> page, Long studentId, Long courseId, String semester);

    StudentCourse getByIdWithDetails(Long id);

    List<StudentCourse> listByStudentId(Long studentId);

    List<StudentCourse> listByCourseId(Long courseId);

}
