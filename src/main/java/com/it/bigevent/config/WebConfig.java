package com.it.bigevent.config;

import com.it.bigevent.interceptors.LoginInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration //配置类 相当于spring的xml配置文件
public class WebConfig implements WebMvcConfigurer {
    @Autowired
    private LoginInterceptor loginInterceptor;
    //配置跨域请求

    //配置拦截器

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        //registry 注册器
        //登录接口和注册接口不拦截
        registry.addInterceptor(loginInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns("/user/login", "/user/register",
                        "/imgs/**", "/css/**", "/js/**");//拦截所有请求，除了login请求以及静态资源
    }
        // 配置静态资源路径
//    @Override
//    public void addResourceHandlers(ResourceHandlerRegistry registry) {
//        registry.addResourceHandler("/static/imgs/**")
//                .addResourceLocations("classpath:/static/imgs/");
//    }
}
//import com.it.bigevent.interceptors.LoginInterceptor;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.web.servlet.config.annotation.CorsRegistry;
//import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
//import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
//import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
//
//@Configuration
//public class WebConfig implements WebMvcConfigurer {
//    @Autowired
//    private LoginInterceptor loginInterceptor;
//
//    // 配置拦截器
//    @Override
//    public void addInterceptors(InterceptorRegistry registry) {
//        registry.addInterceptor(loginInterceptor)
//                .addPathPatterns("/**") // 拦截所有请求
//                .excludePathPatterns("/user/login", "/user/register"); // 排除登录和注册接口
//    }
//
//    // 配置静态资源路径
//    @Override
//    public void addResourceHandlers(ResourceHandlerRegistry registry) {
//        registry.addResourceHandler("/static/imgs/**")
//                .addResourceLocations("classpath:/static/imgs/");
//    }
//
//    // 配置跨域请求
//    @Override
//    public void addCorsMappings(CorsRegistry registry) {
//        registry.addMapping("/**")
//                .allowedOrigins("http://example.com") // 指定允许的域名
//                .allowedMethods("GET", "POST", "PUT", "DELETE") // 指定允许的请求方法
//                .allowedHeaders("*") // 指定允许的请求头
//                .allowCredentials(true); // 是否允许发送Cookie
//    }
//}