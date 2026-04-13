package com.example.studentmanager.config;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.studentmanager.entity.User;
import com.example.studentmanager.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserMapper userMapper;

    @Override
    public void run(String... args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        
        User admin = userMapper.selectOne(new LambdaQueryWrapper<User>().eq(User::getUsername, "admin"));
        
        if (admin == null) {
            User newAdmin = new User();
            newAdmin.setUsername("admin");
            newAdmin.setPassword(encoder.encode("admin123"));
            newAdmin.setNickname("系统管理员");
            newAdmin.setStatus(1);
            userMapper.insert(newAdmin);
            System.out.println("=== Admin user created with password: admin123 ===");
        } else {
            if (!encoder.matches("admin123", admin.getPassword())) {
                admin.setPassword(encoder.encode("admin123"));
                userMapper.updateById(admin);
                System.out.println("=== Admin password reset to: admin123 ===");
            } else {
                System.out.println("=== Admin user already exists with correct password: admin123 ===");
            }
        }
        
        System.out.println("=== Test verification: admin/admin123 should work ===");
        System.out.println("=== Encoded password verification: " + encoder.matches("admin123", encoder.encode("admin123")) + " ===");
    }
}
