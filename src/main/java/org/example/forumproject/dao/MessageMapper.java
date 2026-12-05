package org.example.forumproject.dao;

import org.apache.ibatis.annotations.Mapper;
import org.example.forumproject.model.Message;

@Mapper
public interface MessageMapper {
    int insert(Message row);

    int insertSelective(Message row);

    Message selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(Message row);

    int updateByPrimaryKey(Message row);
}