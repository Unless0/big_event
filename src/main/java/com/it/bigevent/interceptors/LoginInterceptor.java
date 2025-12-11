package com.it.bigevent.interceptors;

import com.it.bigevent.dom.Result;
import com.it.bigevent.utils.JwtUtil;
import com.it.bigevent.utils.ThreadLocalUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Map;

@Component // 注册为拦截器 注入IOC容器
public class LoginInterceptor implements HandlerInterceptor {
    /**
     * 预处理 拦截器
     * @param request
     * @param response
     * @param handler
     * @return
     * @throws Exception
     */
    @Autowired
    private StringRedisTemplate redisTemplate;
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getHeader("Authorization"); // 获取请求头中的Authorization
        //验证token 在请求头中 名称为Authorization
        try {
//            从redis中获取相同的token
            ValueOperations<String, String> operations = redisTemplate.opsForValue();
            String redisToken = operations.get(token);
            if(redisToken == null){
//                token失效
                throw new RuntimeException("token失效");
            }
            Map<String, Object> claims = JwtUtil.parseToken(token);
            //把业务数据放到ThreadLocal中
            ThreadLocalUtil.set(claims);
            //验证token 是否有效 成功放行
            return true;
        } catch (Exception e) {
            //http相应状态码为401
            response.setStatus(401);
            return false; // 验证失败不放行
        }
    }

    /**
     * 响应结束后的操作
     * @param request
     * @param response
     * @param handler
     * @param ex
     * @throws Exception
     */
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        //清除ThreadLocal 防止内存泄漏
        ThreadLocalUtil.remove();
    }
}
