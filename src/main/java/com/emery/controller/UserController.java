package com.emery.controller;

import com.emery.pojo.User;
import com.emery.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//用户信息控制器
@RestController
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/list")
    public List<User> list() {
        //调用service，获取到所有的用户数据
        return userService.findAll();
    }
}
