package com.example.studentmanager.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.studentmanager.entity.StudentCourse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface StudentCourseMapper extends BaseMapper<StudentCourse> {

    IPage<StudentCourse> selectPageWithDetails(IPage<StudentCourse> page,
                                               @Param("studentId") Long studentId,
                                               @Param("courseId") Long courseId,
                                               @Param("semester") String semester);

    @Select("SELECT sc.*, s.name as student_name, s.student_no, c.name as course_name, c.course_no " +
            "FROM student_course sc " +
            "LEFT JOIN student s ON sc.student_id = s.id " +
            "LEFT JOIN course c ON sc.course_id = c.id " +
            "WHERE sc.id = #{id}")
    StudentCourse selectByIdWithDetails(Long id);

    @Select("SELECT sc.*, s.name as student_name, s.student_no, c.name as course_name, c.course_no " +
            "FROM student_course sc " +
            "LEFT JOIN student s ON sc.student_id = s.id " +
            "LEFT JOIN course c ON sc.course_id = c.id " +
            "WHERE sc.student_id = #{studentId}")
    List<StudentCourse> selectByStudentId(Long studentId);

    @Select("SELECT sc.*, s.name as student_name, s.student_no, c.name as course_name, c.course_no " +
            "FROM student_course sc " +
            "LEFT JOIN student s ON sc.student_id = s.id " +
            "LEFT JOIN course c ON sc.course_id = c.id " +
            "WHERE sc.course_id = #{courseId}")
    List<StudentCourse> selectByCourseId(Long courseId);

}
