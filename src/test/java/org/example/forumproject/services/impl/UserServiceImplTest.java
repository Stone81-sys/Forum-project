package org.example.forumproject.services.impl;

import org.example.forumproject.model.User;
import org.example.forumproject.services.IUserService;
import org.example.forumproject.utils.MD5Util;
import org.example.forumproject.utils.UUIDUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;

@SpringBootTest
class UserServiceImplTest {

    @Autowired
    IUserService iUserService;

    @Test
    void createNormalUser() {
        User user=new User();

        String salt=UUIDUtil.UUID_32();
        user.setSalt(salt);

        user.setPassword(MD5Util.md5Salt("12345",salt));
        user.setNickname("张三");
        user.setUsername("其实我叫李四");

        Date date =new Date();
        user.setCreateTime(date);
        user.setUpdateTime(date);

        iUserService.createNormalUser(user);

        System.out.println(user);
    }
}