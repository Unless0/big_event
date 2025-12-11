package com.it.bigevent.controller;

import com.it.bigevent.dom.Article;
import com.it.bigevent.dom.Result;
import com.it.bigevent.dom.User;
import com.it.bigevent.service.UserService;
import com.it.bigevent.utils.JwtUtil;
import com.it.bigevent.utils.Md5Util;
import com.it.bigevent.utils.ThreadLocalUtil;
import jakarta.validation.constraints.Pattern;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.validator.constraints.URL;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Slf4j
@RestController
@RequestMapping("/user")
@Validated
public class UserController {
    /**
     * @Validated 作用: 开启数据校验
     */

    @Autowired
    private UserService userService;

    @Autowired
    private StringRedisTemplate redisTemplate;

    /**
     * @Pattern(regexp = "^[a-zA-Z0-9_]{5,16}$") 作用: 数据校验,正则表达式,5-16位
     * ^[a-zA-Z0-9_]{5,16}$ 正则表达式解释: 匹配一个字符串，该字符串的长度为 5 到 16 个字符，并且这些字符只能是 大小写字母（a-z 或 A-Z）、数字（0-9）或下划线（_）
     * <p>
     * 注册
     */
    @PostMapping("/register")
    public Result register(@Pattern(regexp = "^[a-zA-Z0-9_]{5,16}$") String username, @Pattern(regexp = "^[a-zA-Z0-9_]{5,16}$") String password) {
        //数据检验 5-16位
        //查询用户
        log.info("用户名:{}", username);
        User u = userService.findByUsername(username);
        if (u != null) {
            return Result.error("用户名已存在!");
        }
        //注册用户
        userService.register(username, password);
        return Result.success();
    }

    /**
     * 登录
     */
    @PostMapping("/login")
    public Result<String> login(@Pattern(regexp = "^[a-zA-Z0-9_]{5,16}$") String username, @Pattern(regexp = "^[a-zA-Z0-9_]{5,16}$") String password) {
        // 数据校验
        //查询用户
        User loginUser = userService.findByUsername(username);
        if (loginUser == null) {
            return Result.error("用户名错误!");
        } else {
            //校验密码
            if (Md5Util.getMD5String(password).equals(loginUser.getPassword())) {
//                //登录成功
                HashMap<String, Object> claims = new HashMap<>();
                claims.put("id", loginUser.getId());
                claims.put("username", loginUser.getUsername());
//              //生成token
                String token = JwtUtil.genToken(claims);

//                把token存储在redis中
                ValueOperations<String, String> operations = redisTemplate.opsForValue();
                operations.set(token,token,1 , TimeUnit.HOURS);
                //返回token
                return Result.success(token);
            }
            return Result.error("密码错误!");
        }
    }

    /**
     * 获取用户信息
     */
    @GetMapping("/userinfo")
    public Result<User> userInfo() {
        //通过ThreadLocalUtil获取用户信息
        Map<String, Object> map = ThreadLocalUtil.get();
        String username = (String) map.get("username");
        User user = userService.findByUsername(username);
        return Result.success(user);
    }

    /**
     * 更新用户信息
     */
    @PutMapping("/update")
    public Result update(@RequestBody @Validated(value = {Article.AddGroup.class}) User user) {
        userService.update(user);
        return Result.success();
    }

    /**
     * 更新用户头像
     */
    @PatchMapping("/update/avater") //@URL 验证
    public Result updateAvater(@RequestParam  String avaterUrl) {
        userService.updateAvater(avaterUrl);
        return Result.success();
    }

    /**
     * 更新用户密码
     */
    @PatchMapping("updatePwd")
    public Result updatePwd(@RequestBody Map<String, String> params ,@RequestHeader("Authorization") String token) {
//        1.手动校验参数
        String oldPwd = params.get("old_Pwd");
        String newPwd = params.get("new_Pwd");
        String rePwd = params.get("re_Pwd");
        if (!StringUtils.hasLength(oldPwd) || !StringUtils.hasLength(newPwd) || !StringUtils.hasLength(rePwd)) {
            return Result.error("缺少必要的参数!");
        }
//        验证原密码是否正确  调用service.findByUsername拿到用户密码
        Map<String, Object> map = ThreadLocalUtil.get();
        String username = (String) map.get("username");
        User loginUser = userService.findByUsername(username);
        if (!loginUser.getPassword().equals(Md5Util.getMD5String(oldPwd))) {
            return Result.error("原密码填写错误!");
        }
        if (!newPwd.equals(rePwd)) {
            return Result.error("两次密码不一致!");
        }
        userService.updatePwd(newPwd);

//        删除redis中的token
        ValueOperations<String, String> operations = redisTemplate.opsForValue();
        operations.getOperations().delete(token);
        // 2.调用service更新密码
        return Result.success();
    }
}
