package com.emery.service.impl;

import com.emery.dao.UserDao;
import com.emery.dao.impl.UserDaoimpl;
import com.emery.pojo.User;
import com.emery.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class UserServiceimpl implements UserService {
    @Autowired//自动注入UserDaoimpl对象
    private UserDao userDao;
    @Override
    public List<User> findAll() {
        //调用dao，获取到所有的用户数据
        List<String> lines = userDao.findAll();
        List<User> userList = lines.stream().map(line -> {
            String[] parts = line.split(",");
            return new User(Integer.parseInt(parts[0]), parts[1], parts[2], parts[3], Integer.parseInt(parts[4]), LocalDate.parse(parts[5], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        }).toList();
        return userList;
    }
}
