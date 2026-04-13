package com.example.studentmanager.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.studentmanager.common.PageResult;
import com.example.studentmanager.common.Result;
import com.example.studentmanager.entity.StudentCourse;
import com.example.studentmanager.service.StudentCourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student-course")
@CrossOrigin
public class StudentCourseController {

    @Autowired
    private StudentCourseService studentCourseService;

    @GetMapping("/page")
    public Result<PageResult<StudentCourse>> page(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) Long studentId,
            @RequestParam(required = false) Long courseId,
            @RequestParam(required = false) String semester) {
        Page<StudentCourse> page = new Page<>(current, size);
        IPage<StudentCourse> result = studentCourseService.pageWithDetails(page, studentId, courseId, semester);
        return Result.success(new PageResult<>(result.getTotal(), result.getRecords()));
    }

    @GetMapping("/student/{studentId}")
    public Result<List<StudentCourse>> listByStudent(@PathVariable Long studentId) {
        List<StudentCourse> list = studentCourseService.listByStudentId(studentId);
        return Result.success(list);
    }

    @GetMapping("/course/{courseId}")
    public Result<List<StudentCourse>> listByCourse(@PathVariable Long courseId) {
        List<StudentCourse> list = studentCourseService.listByCourseId(courseId);
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result<StudentCourse> getById(@PathVariable Long id) {
        StudentCourse studentCourse = studentCourseService.getByIdWithDetails(id);
        if (studentCourse == null) {
            return Result.error("选课记录不存在");
        }
        return Result.success(studentCourse);
    }

    @PostMapping
    public Result<Void> save(@RequestBody StudentCourse studentCourse) {
        LambdaQueryWrapper<StudentCourse> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(StudentCourse::getStudentId, studentCourse.getStudentId())
               .eq(StudentCourse::getCourseId, studentCourse.getCourseId());
        if (studentCourseService.count(wrapper) > 0) {
            return Result.error("该学生已选此课程");
        }
        boolean success = studentCourseService.save(studentCourse);
        return success ? Result.success() : Result.error("添加失败");
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody StudentCourse studentCourse) {
        studentCourse.setId(id);
        boolean success = studentCourseService.updateById(studentCourse);
        return success ? Result.success() : Result.error("更新失败");
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        boolean success = studentCourseService.removeById(id);
        return success ? Result.success() : Result.error("删除失败");
    }

}
