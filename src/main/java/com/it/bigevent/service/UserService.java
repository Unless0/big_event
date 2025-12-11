package com.it.bigevent.service;

import com.it.bigevent.dom.User;

public interface UserService {
    ////根据用户名查询用户
    User findByUsername(String username);

    //注册用户
    void register(String username, String password);

    //更新用户信息
    void update(User user);

    //更新用户头像
    void updateAvater(String avaterUrl);
    //更新用户密码
    void updatePwd(String newPwd);
}
