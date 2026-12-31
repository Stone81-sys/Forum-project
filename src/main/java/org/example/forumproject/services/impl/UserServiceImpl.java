package org.example.forumproject.services.impl;

import com.alibaba.druid.util.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.example.forumproject.common.AppResult;
import org.example.forumproject.common.ResultCode;
import org.example.forumproject.dao.UserMapper;
import org.example.forumproject.exception.ApplicationException;
import org.example.forumproject.model.User;
import org.example.forumproject.services.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
@Slf4j
public class UserServiceImpl implements IUserService {
    @Autowired
    UserMapper userMapper;

    @Override
    public void createNormalUser(User user) {
        //参数传入不全
        if(user==null|| StringUtils.isEmpty(user.getUsername())
                || StringUtils.isEmpty(user.getPassword())
                || StringUtils.isEmpty(user.getNickname())
                || StringUtils.isEmpty(user.getSalt())
        ){
            log.error(ResultCode.FAILED_PARAMS_VALIDATE.toString());
            throw new ApplicationException(AppResult.faluse(ResultCode.FAILED_PARAMS_VALIDATE));
        }

        //用户已存在
        User user1=userMapper.selectByName(user.getUsername());
        if(user1!=null){
            log.error(ResultCode.FAILED_USER_EXISTS.toString());
            throw  new ApplicationException(AppResult.faluse(ResultCode.FAILED_USER_EXISTS));
        }

        //添加默认值
        if(user.getGender()==null){
            user.setGender((byte) 2);

        }
        if(user.getArticleCount()==null){
            user.setArticleCount(0);

        }
        if(user.getIsAdmin()==null){
            user.setIsAdmin((byte) 0);

        }
        if(user.getState()==null){
            user.setState((byte) 0);

        }
        if(user.getDeleteState()==null){
            user.setDeleteState((byte) 0);

        }

        Date date=new Date();
        user.setCreateTime(date);
        user.setUpdateTime(date);

        //新增识败
        int row= userMapper.insert(user);
        if(row!=1){
            log.error(ResultCode.FAILED_CREATE.toString());
            throw new ApplicationException(AppResult.faluse(ResultCode.FAILED_CREATE));
        }

        //新增成功
        log.info("新增用户成功username="+user.getUsername());

    }
}
