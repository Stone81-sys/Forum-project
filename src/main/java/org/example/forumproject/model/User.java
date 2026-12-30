package org.example.forumproject.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Schema(description = "用户信息")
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

    @Schema(description = "头像地址")
    private String avatarUrl;

    @Schema(description = "发帖数量")
    private Integer articleCount;

    @Schema(description = "是否管理员")
    private Byte isAdmin;

    @Schema(description = "个人简介")
    private String remark;

    private Byte state;

    private Byte deleteState;

    private Date createTime;

    private Date updateTime;
}
