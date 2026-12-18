package org.example.forumproject.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

//generate
@Configuration
@MapperScan("org.example.forumproject.dao")
public class MybatisConfig {
}
