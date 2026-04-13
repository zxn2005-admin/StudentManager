package com.example.studentmanager.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.studentmanager.entity.Student;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface StudentMapper extends BaseMapper<Student> {

    @Select("SELECT s.*, c.name as clazz_name FROM student s LEFT JOIN clazz c ON s.clazz_id = c.id WHERE s.id = #{id}")
    Student selectByIdWithClazz(Long id);

    Page<Student> selectPageWithClazz(Page<Student> page, 
                                       @Param("name") String name, 
                                       @Param("studentNo") String studentNo,
                                       @Param("clazzId") Long clazzId);

    @Select("SELECT COUNT(*) FROM student WHERE status = 1")
    Long selectActiveCount();

}
