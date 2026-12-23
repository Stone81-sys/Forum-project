package org.example.forumproject.exception;

import lombok.extern.slf4j.Slf4j;
import org.example.forumproject.common.AppResult;
import org.example.forumproject.common.ResultCode;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHander {
    @ResponseBody
    @ExceptionHandler(ApplicationException.class)
    public AppResult applicationException(ApplicationException e){
        //这两个方法都来自于它继承的那个东东
        e.printStackTrace();
        log.error(e.getMessage());

        if(e.errorResult!=null){
            return e.getErrorResult();
        }

        if(e.getMessage()==null||e.getMessage().equals("")){
            return AppResult.faluse(ResultCode.ERROR_SERVICES);
        }

        //e.errorResult为空返回具体信息
        return AppResult.faluse(e.getMessage());
    }

    //ApplicationException捕获不到的异常
    @ResponseBody
    @ExceptionHandler(Exception.class)
    public AppResult exceptionHander(Exception e){
        e.printStackTrace();
        log.error(e.getMessage());

        if(e.getMessage()==null||e.getMessage().equals("")){
            return AppResult.faluse(ResultCode.ERROR_SERVICES);
        }

        //返回具体信息
        return AppResult.faluse(e.getMessage());
    }
}
