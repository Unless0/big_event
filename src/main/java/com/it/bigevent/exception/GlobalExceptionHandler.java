package com.it.bigevent.exception;


import com.it.bigevent.dom.Result;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @RestControllerAdvice 作用: 全局异常处理标识
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(value = Exception.class)
    public Result handleException(Exception e) {
        /**
         * 打印异常信息
         * StringUtils.hasLength(e.getMessage()) 判断异常信息是否为空
         * StringUtils.hasLength(e.getMessage()) ? e.getMessage() : "服务器异常" 判断异常信息是否为空,如果不为空则返回异常信息,如果为空则返回"服务器异常"
         */
        e.printStackTrace();
        return Result.error(StringUtils.hasLength(e.getMessage()) ? e.getMessage() : "操作失败！");
    }
}
