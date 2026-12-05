package org.example.forumproject.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan("org.example.forumproject.dao")
public class MybatisConfig {
}
