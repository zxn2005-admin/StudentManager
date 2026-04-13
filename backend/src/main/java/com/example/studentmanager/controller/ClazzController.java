package com.example.studentmanager.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.studentmanager.common.PageResult;
import com.example.studentmanager.common.Result;
import com.example.studentmanager.entity.Clazz;
import com.example.studentmanager.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clazz")
@CrossOrigin
public class ClazzController {

    @Autowired
    private ClazzService clazzService;

    @GetMapping("/page")
    public Result<PageResult<Clazz>> page(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String name) {
        Page<Clazz> page = new Page<>(current, size);
        LambdaQueryWrapper<Clazz> wrapper = new LambdaQueryWrapper<>();
        if (name != null && !name.isEmpty()) {
            wrapper.like(Clazz::getName, name);
        }
        wrapper.orderByDesc(Clazz::getCreateTime);
        Page<Clazz> result = clazzService.page(page, wrapper);
        return Result.success(new PageResult<>(result.getTotal(), result.getRecords()));
    }

    @GetMapping("/list")
    public Result<List<Clazz>> list() {
        LambdaQueryWrapper<Clazz> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(Clazz::getName);
        return Result.success(clazzService.list(wrapper));
    }

    @GetMapping("/{id}")
    public Result<Clazz> getById(@PathVariable Long id) {
        Clazz clazz = clazzService.getById(id);
        if (clazz == null) {
            return Result.error("班级不存在");
        }
        return Result.success(clazz);
    }

    @PostMapping
    public Result<Void> save(@RequestBody Clazz clazz) {
        boolean success = clazzService.save(clazz);
        return success ? Result.success() : Result.error("添加失败");
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody Clazz clazz) {
        clazz.setId(id);
        boolean success = clazzService.updateById(clazz);
        return success ? Result.success() : Result.error("更新失败");
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        boolean success = clazzService.removeById(id);
        return success ? Result.success() : Result.error("删除失败");
    }

}
