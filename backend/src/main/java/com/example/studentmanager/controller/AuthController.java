package com.example.studentmanager.controller;

import com.example.studentmanager.common.Result;
import com.example.studentmanager.entity.User;
import com.example.studentmanager.service.UserService;
import com.example.studentmanager.utils.JwtUtil;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@Validated
@CrossOrigin
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody @Validated LoginRequest request) {
        User user = userService.login(request.getUsername(), request.getPassword());
        if (user == null) {
            return Result.error("用户名或密码错误");
        }

        String token = JwtUtil.generateToken(user.getId(), user.getUsername());
        
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("user", user);
        data.put("password", request.getPassword());

        return Result.success(data);
    }

    @GetMapping("/info")
    public Result<User> info(@RequestHeader(value = "Authorization", required = false) String token) {
        if (token == null || !token.startsWith("Bearer ")) {
            return Result.error(401, "未登录");
        }
        token = token.substring(7);
        if (!JwtUtil.validateToken(token)) {
            return Result.error(401, "Token 已过期");
        }
        Long userId = JwtUtil.getUserIdFromToken(token);
        User user = userService.getById(userId);
        if (user == null || user.getStatus() != 1) {
            return Result.error(401, "用户不存在");
        }
        user.setPassword(null);
        return Result.success(user);
    }

    @Data
    public static class LoginRequest {
        @NotBlank(message = "用户名不能为空")
        private String username;
        @NotBlank(message = "密码不能为空")
        private String password;
    }

}
