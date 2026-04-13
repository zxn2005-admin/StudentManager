package com.example.studentmanager.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.studentmanager.entity.Clazz;
import com.example.studentmanager.mapper.ClazzMapper;
import com.example.studentmanager.service.ClazzService;
import org.springframework.stereotype.Service;

@Service
public class ClazzServiceImpl extends ServiceImpl<ClazzMapper, Clazz> implements ClazzService {

    @Override
    public void updateStudentCount(Long clazzId) {
        updateStudentCountWithSync(clazzId);
    }

    private void updateStudentCountWithSync(Long clazzId) {
        synchronized (this) {
            baseMapper.updateStudentCount(clazzId);
        }
    }
}
