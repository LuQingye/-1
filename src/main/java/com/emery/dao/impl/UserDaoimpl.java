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
        try (InputStream inputStream = this.getClass().getClassLoader().getResourceAsStream("user.txt")) {
            if (inputStream == null) {
                throw new UserDataAccessException("Resource user.txt not found");
            }
            return IoUtil.readLines(inputStream, StandardCharsets.UTF_8, new ArrayList<>());
        } catch (UserDataAccessException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new UserDataAccessException("Failed to read resource user.txt", ex);
        }
    }
}
