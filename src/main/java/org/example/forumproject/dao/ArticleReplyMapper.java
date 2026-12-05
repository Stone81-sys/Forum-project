package org.example.forumproject.dao;

import org.apache.ibatis.annotations.Mapper;
import org.example.forumproject.model.ArticleReply;

@Mapper
public interface ArticleReplyMapper {
    int insert(ArticleReply row);

    int insertSelective(ArticleReply row);

    ArticleReply selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(ArticleReply row);

    int updateByPrimaryKey(ArticleReply row);
}