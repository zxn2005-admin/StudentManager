package com.example.studentmanager.controller;

import com.example.studentmanager.common.Result;
import com.example.studentmanager.service.ClazzService;
import com.example.studentmanager.service.CourseService;
import com.example.studentmanager.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/statistics")
@CrossOrigin
public class StatisticsController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private ClazzService clazzService;

    @Autowired
    private CourseService courseService;

    @GetMapping
    public Result<Map<String, Long>> getStatistics() {
        Map<String, Long> data = new HashMap<>();
        data.put("studentCount", studentService.getActiveCount());
        data.put("clazzCount", clazzService.count());
        data.put("courseCount", courseService.getActiveCount());
        return Result.success(data);
    }

}
