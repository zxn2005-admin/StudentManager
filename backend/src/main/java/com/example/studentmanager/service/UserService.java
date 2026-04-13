package com.example.studentmanager.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.studentmanager.entity.User;

public interface UserService extends IService<User> {

    User login(String username, String password);

    User getByUsername(String username);

}
