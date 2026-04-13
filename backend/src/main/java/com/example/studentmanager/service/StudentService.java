package com.example.studentmanager.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.studentmanager.entity.Student;

public interface StudentService extends IService<Student> {

    IPage<Student> pageWithClazz(IPage<Student> page, String name, String studentNo, Long clazzId);

    Student getByIdWithClazz(Long id);

    Long getActiveCount();

}
