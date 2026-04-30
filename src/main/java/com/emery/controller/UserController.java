package com.emery.controller;

import cn.hutool.core.io.IoUtil;
import com.emery.pojo.User;
import com.emery.service.UserService;
import com.emery.service.impl.UserServiceimpl;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

//用户信息控制器
@RestController
public class UserController {
//    @Qualifier("userServiceimpl")
//    @Autowired
    @Resource(name="userServiceimpl2")
    private UserService userService;
    @RequestMapping("/list")
    public List<User> list(){
        //调用service，获取到所有的用户数据
        return userService.findAll();
    }
}
