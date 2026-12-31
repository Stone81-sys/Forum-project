package org.example.forumproject.controller;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.example.forumproject.common.AppResult;
import org.example.forumproject.common.ResultCode;
import org.example.forumproject.model.User;
import org.example.forumproject.services.IUserService;
import org.example.forumproject.utils.MD5Util;
import org.example.forumproject.utils.UUIDUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name="用户接口")
@RestController
@Slf4j
@RequestMapping("/user")
public class UserController {
    @Autowired
    IUserService iUserService;

    @PostMapping("/register")
    public AppResult register(
            @Parameter(description = "username") @RequestParam("username") @NotNull String username,
            @Parameter(description = "nickname") @RequestParam("nickname") @NotNull String nickname,
            @Parameter(description = "password") @RequestParam("password") @NotNull String password,
            @Parameter(description = "passwordRepeat") @RequestParam("passwordRepeat") @NotNull String passwordRepeat)
    {
        if(!password.equals(passwordRepeat)){
            log.error(ResultCode.FAILED_PARAMS_VALIDATE.toString());
            return AppResult.faluse(ResultCode.FAILED_PARAMS_VALIDATE);
        }

        User user=new User();

        user.setUsername(username);
        user.setNickname(nickname);

        String salt= UUIDUtil.UUID_32();
        user.setSalt(salt);
        user.setPassword(MD5Util.md5Salt(password,salt));

        iUserService.createNormalUser(user);

        log.info(ResultCode.SUCCESS.toString());
        return  AppResult.success();
    }

}
