package com.it.bigevent.dom;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Description: 返回结果类
 * @NoArgsConstructor 编译时自动给实体类提供无参构造方法
 * @AllArgsConstructor  编译时自动给实体类提供有参构造方法
 *
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Result<T> {
    private int code; // 0表示成功，1表示失败
    private String msg; // 返回提示信息
    private T data; // 返回数据

    public static <E> Result<E> success(E data) {
        return new Result<E>(0, "操作成功！", data);
    }
    public static Result  success() {
        return new Result(0, "操作成功！", null);
    }


    public static Result error (String msg ){
            return new Result(1,msg,null);
    }
}
