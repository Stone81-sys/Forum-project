package org.example.forumproject.model;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@ApiModel("用户信息")
@Data
public class User {
    private Long id;

    private String username;

    private String password;

    private String nickname;

    private String phoneNum;

    private String email;

    private Byte gender;

    private String salt;

    @ApiModelProperty("头像地址")
    private String avatarUrl;

    @ApiModelProperty("发帖数量")
    private Integer articleCount;

    @ApiModelProperty("是否管理员")
    private Byte isAdmin;

    @ApiModelProperty("个人简介")
    private String remark;

    private Byte state;

    private Byte deleteState;

    private Date createTime;

    private Date updateTime;
}