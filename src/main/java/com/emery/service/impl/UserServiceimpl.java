package com.emery.service.impl;

import com.emery.dao.UserDao;
import com.emery.pojo.User;
import com.emery.service.UserService;
import com.emery.support.UserLineParser;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceimpl implements UserService {
    private final UserDao userDao;
    private final UserLineParser userLineParser;

    public UserServiceimpl(UserDao userDao, UserLineParser userLineParser) {
        this.userDao = userDao;
        this.userLineParser = userLineParser;
    }

    @Override
    public List<User> findAll() {
        //调用dao，获取到所有的用户数据
        List<String> lines = userDao.findAll();
        return lines.stream().map(userLineParser::parse).toList();
    }
}
