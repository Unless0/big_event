package com.it.bigevent.anno;

import com.it.bigevent.validation.StateValidation;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import jakarta.validation.constraints.NotEmpty;

import java.lang.annotation.Documented;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.ElementType.TYPE_USE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

//自定义注解
@Documented //元注解 ，用于描述注解的注解，可以用来生成文档

@Target({ METHOD, FIELD, ANNOTATION_TYPE, CONSTRUCTOR, PARAMETER, TYPE_USE }) //元注解，用于指定注解可以使用的位置
@Retention(RUNTIME) //元注解，用于指定注解的生命周期
@Constraint(validatedBy = {StateValidation.class}) //元注解，用于指定注解的验证器
public @interface State {
//    提供校验失败后的提示信息
    String message() default "state参数的值只能是已发布或者草稿";
//指定分组
    Class<?>[] groups() default { };
//负载 获取到state注解的附加信息
    Class<? extends Payload>[] payload() default { };
}
