package com.it.bigevent.service.impl;

import com.it.bigevent.dom.User;
import com.it.bigevent.mapper.UserMapper;
import com.it.bigevent.service.UserService;
import com.it.bigevent.utils.Md5Util;
import com.it.bigevent.utils.ThreadLocalUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;

    @Override
    public User findByUsername(String username) {
        return userMapper.findByUsername(username);
    }

    @Override
    public void register(String username, String password) {

        //密码需要加密  md5加密
        String md5password = Md5Util.getMD5String(password);

        userMapper.register(username, md5password);
    }

    @Override
    public void update(User user) {
        //获取当前系统时间
        user.setUpdateTime(LocalDateTime.now());
        userMapper.update(user);
    }

    @Override
    public void updateAvater(String avaterUrl) {
        //获取当前登录用户id
        Map<String, Object> map = ThreadLocalUtil.get();
        Integer id = (Integer) map.get("id");
        userMapper.updateAvater(avaterUrl, id);
    }

    @Override
    public void updatePwd(String newPwd) {
        Map<String, Object> map = ThreadLocalUtil.get();
        Integer id = (Integer) map.get("id");
        userMapper.updatePwd(Md5Util.getMD5String(newPwd), id);
    }
}
