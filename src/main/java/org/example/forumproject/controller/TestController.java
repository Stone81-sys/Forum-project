package org.example.forumproject.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.example.forumproject.exception.ApplicationException;
import org.springframework.web.bind.annotation.*;

@Api(tags = "测试类相关接口")
@RequestMapping("/test")
@RestController
public class TestController {
    /**
     * 测试自定义类
     */
    @ApiOperation("测试接口1:显示自定义异常信息")
    @GetMapping("/appexception")
    public void wa(){
        throw new ApplicationException("app");
    }

    @ApiOperation("测试接口2:显示异常信息")
    @GetMapping("/exception")
    public void huhu()  {
        throw new RuntimeException("ex");
    }

    @ApiOperation("测试接口3:按照传入的信息显示你好信息")
    @PostMapping("hello")
    public String helloByName(@ApiParam("姓名")  @RequestParam("name") String name){
        return "hello"+name;
    }
}
