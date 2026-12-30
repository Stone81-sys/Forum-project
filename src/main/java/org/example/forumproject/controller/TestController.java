package org.example.forumproject.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.forumproject.exception.ApplicationException;
import org.springframework.web.bind.annotation.*;

@Tag(name = "测试类相关接口")
@RequestMapping("/test")
@RestController
public class TestController {
    /**
     * 测试自定义类
     */
    @Operation(summary = "测试接口1:显示自定义异常信息")
    @GetMapping("/appexception")
    public void wa(){
        throw new ApplicationException("app");
    }

    @Operation(summary = "测试接口2:显示异常信息")
    @GetMapping("/exception")
    public void huhu()  {
        throw new RuntimeException("ex");
    }

    @Operation(summary = "测试接口3:按照传入的信息显示你好信息")
    @PostMapping("hello")
    public String helloByName(@Parameter(description = "姓名")  @RequestParam("name") String name){
        return "hello"+name;
    }
}
