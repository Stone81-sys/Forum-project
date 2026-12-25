package org.example.forumproject.controller;

import org.example.forumproject.exception.ApplicationException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
//测试接口
@RequestMapping("/test")
@Controller
public class TestController {
    @RequestMapping("/appexception")
    public void wa(){
        throw new ApplicationException("app");
    }

    @RequestMapping("/exception")
    public void huhu()  {
        throw new RuntimeException("ex");
    }
}
