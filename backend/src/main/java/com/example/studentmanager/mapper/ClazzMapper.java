package com.example.studentmanager.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.studentmanager.entity.Clazz;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface ClazzMapper extends BaseMapper<Clazz> {

    @Update("UPDATE clazz SET student_count = (SELECT COUNT(*) FROM student WHERE clazz_id = #{clazzId}) WHERE id = #{clazzId}")
    void updateStudentCount(Long clazzId);

}
