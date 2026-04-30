package com.emery.dao.impl;

import cn.hutool.core.io.IoUtil;
import com.emery.dao.UserDao;
import com.emery.support.UserDataAccessException;
import org.springframework.stereotype.Repository;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Repository("userDao") //将当前类交给IOC容器管理
public class UserDaoimpl implements UserDao {
    @Override
    public List<String> findAll() {
        InputStream in = this.getClass().getClassLoader().getResourceAsStream("user.txt");
        if (in == null) {
            throw new UserDataAccessException("Resource user.txt not found");
        }
        ArrayList<String> lines = IoUtil.readLines(in, StandardCharsets.UTF_8,new ArrayList<>());
        return lines;
    }
}
