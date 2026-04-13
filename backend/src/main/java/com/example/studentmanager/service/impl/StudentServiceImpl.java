package com.example.studentmanager.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.studentmanager.entity.Student;
import com.example.studentmanager.mapper.StudentMapper;
import com.example.studentmanager.service.ClazzService;
import com.example.studentmanager.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.Serializable;

@Service
public class StudentServiceImpl extends ServiceImpl<StudentMapper, Student> implements StudentService {

    @Autowired
    private ClazzService clazzService;

    @Override
    public IPage<Student> pageWithClazz(IPage<Student> page, String name, String studentNo, Long clazzId) {
        return baseMapper.selectPageWithClazz(page, name, studentNo, clazzId);
    }

    @Override
    public Student getByIdWithClazz(Long id) {
        return baseMapper.selectByIdWithClazz(id);
    }

    @Override
    public Long getActiveCount() {
        return baseMapper.selectActiveCount();
    }

    @Override
    @Transactional
    public boolean save(Student student) {
        boolean result = super.save(student);
        if (result && student.getClazzId() != null) {
            clazzService.updateStudentCount(student.getClazzId());
        }
        return result;
    }

    @Override
    @Transactional
    public boolean updateById(Student student) {
        Student oldStudent = getById(student.getId());
        boolean result = super.updateById(student);
        if (result && oldStudent != null) {
            if (oldStudent.getClazzId() != null) {
                clazzService.updateStudentCount(oldStudent.getClazzId());
            }
            if (student.getClazzId() != null && !student.getClazzId().equals(oldStudent.getClazzId())) {
                clazzService.updateStudentCount(student.getClazzId());
            }
        }
        return result;
    }

    @Override
    @Transactional
    public boolean removeById(Serializable id) {
        Student student = getById(id);
        if (student == null) {
            return false;
        }
        boolean result = super.removeById(id);
        if (result && student.getClazzId() != null) {
            clazzService.updateStudentCount(student.getClazzId());
        }
        return result;
    }

}
