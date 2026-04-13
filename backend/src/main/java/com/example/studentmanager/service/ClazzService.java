package com.example.studentmanager.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.studentmanager.entity.Clazz;

public interface ClazzService extends IService<Clazz> {

    void updateStudentCount(Long clazzId);

}
