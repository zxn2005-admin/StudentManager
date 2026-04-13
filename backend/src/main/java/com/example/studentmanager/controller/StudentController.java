package com.example.studentmanager.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.studentmanager.common.PageResult;
import com.example.studentmanager.common.Result;
import com.example.studentmanager.entity.Clazz;
import com.example.studentmanager.entity.Student;
import com.example.studentmanager.service.ClazzService;
import com.example.studentmanager.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
@CrossOrigin
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private ClazzService clazzService;

    @GetMapping("/page")
    public Result<PageResult<Student>> page(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String studentNo,
            @RequestParam(required = false) Long clazzId) {
        Page<Student> page = new Page<>(current, size);
        IPage<Student> result = studentService.pageWithClazz(page, name, studentNo, clazzId);
        
        result.getRecords().forEach(student -> {
            if (student.getClazzId() != null) {
                Clazz clazz = clazzService.getById(student.getClazzId());
                student.setClazz(clazz);
            }
        });
        
        return Result.success(new PageResult<>(result.getTotal(), result.getRecords()));
    }

    @GetMapping("/list")
    public Result<List<Student>> list() {
        LambdaQueryWrapper<Student> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Student::getStatus, 1);
        wrapper.orderByAsc(Student::getStudentNo);
        List<Student> students = studentService.list(wrapper);
        students.forEach(student -> student.setClazz(null));
        return Result.success(students);
    }

    @GetMapping("/{id}")
    public Result<Student> getById(@PathVariable Long id) {
        Student student = studentService.getByIdWithClazz(id);
        if (student == null) {
            return Result.error("学生不存在");
        }
        return Result.success(student);
    }

    @PostMapping
    public Result<Void> save(@RequestBody Student student) {
        boolean success = studentService.save(student);
        return success ? Result.success() : Result.error("添加失败");
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody Student student) {
        student.setId(id);
        boolean success = studentService.updateById(student);
        return success ? Result.success() : Result.error("更新失败");
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        boolean success = studentService.removeById(id);
        return success ? Result.success() : Result.error("删除失败");
    }

}
