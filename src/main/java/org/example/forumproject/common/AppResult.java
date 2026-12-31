package org.example.forumproject.common;

import lombok.Data;

/*同意结果处理*/
@Data
public class AppResult<T> {

    Integer code;
    String message;
    T data;

    public AppResult(){};

    public AppResult( String message , Integer code) {
        this(message , code,null);
    }

    public AppResult(String message, Integer code, T data) {
        this.message = message;
        this.code = code;
        this.data = data;
    }

    /*
    * 成功时返回结果
    */

    public static AppResult success(){
        return new AppResult(ResultCode.SUCCESS.getMessage(),ResultCode.SUCCESS.getCode(), null);

    }

    public static AppResult success(String message){
        return new AppResult(message,ResultCode.SUCCESS.getCode(), null);

    }

    public <T> AppResult<T> success(T data){
        return new AppResult(ResultCode.SUCCESS.getMessage(),ResultCode.SUCCESS.getCode(), data);

    }

    public <T> AppResult<T> success(String message , T data){
        return new AppResult(message,ResultCode.SUCCESS.getCode(), data);

    }
    /*
    * 失败时返回结果
    * */

    public static AppResult faluse(){
        return new AppResult(ResultCode.FAILED.getMessage(),ResultCode.FAILED.getCode());

    }

    public static AppResult faluse(String message){
        return new AppResult(message,ResultCode.FAILED.getCode());

    }

    public static AppResult faluse(ResultCode resultCode){
        return new AppResult(resultCode.getMessage(),resultCode.getCode());
    }

}
