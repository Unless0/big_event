package com.it.bigevent.dom;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.NonNull;

import java.time.LocalDateTime;

/**
 * @Data 编译时自动给实体类提供set, get, tostring等方法
 * 来自lombok 插件依赖
 */
@Data
public class User {
    @NonNull
    private int id; //用户id
    private String username;    //用户名

    @JsonIgnore //让SpringMVC把当前对象转换成json字符串时，忽略password
    private String password;    //密码

    @NotEmpty
//    @Pattern(regexp = "^\\s{1,10}$")
    private String nickname;    //昵称

    @NotEmpty
    @Email
    private String email;   //邮箱
    private String userPic;    //头像
    private LocalDateTime createTime;    //创建时间
    private LocalDateTime updateTime;  //修改时间

}
