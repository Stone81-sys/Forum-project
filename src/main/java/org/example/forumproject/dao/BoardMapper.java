package org.example.forumproject.dao;

import org.apache.ibatis.annotations.Mapper;
import org.example.forumproject.model.Board;

@Mapper
public interface BoardMapper {
    int insert(Board row);

    int insertSelective(Board row);

    Board selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(Board row);

    int updateByPrimaryKey(Board row);
}