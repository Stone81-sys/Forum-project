package org.example.forumproject.dao;

import org.apache.ibatis.annotations.Mapper;
import org.example.forumproject.model.User;

@Mapper
public interface UserMapper {
    int insert(User row);

    int insertSelective(User row);

    User selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(User row);

    int updateByPrimaryKey(User row);
}