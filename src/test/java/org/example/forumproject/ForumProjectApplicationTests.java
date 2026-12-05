package org.example.forumproject;

import jakarta.annotation.Resource;
import org.example.forumproject.dao.UserMapper;
import org.example.forumproject.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

@SpringBootTest
class ForumProjectApplicationTests {
    @Resource
    private DataSource dataSource;

    @Autowired
    private UserMapper userMapper;
    @Test
    public void testMybatis () {
        User user = userMapper.selectByPrimaryKey(1l);
        System.out.println(user.toString());
        System.out.println(user.getUsername());
    }

    @Test
    public void testConnection () throws SQLException {
        System.out.println("dataSource = " + dataSource.getClass());
        Connection connection = dataSource.getConnection();
        System.out.println("connection = " + connection);
        connection.close();
    }
    @Test
    void contextLoads() {
        System.out.println("你好");
    }

}
