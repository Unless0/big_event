package com.it.bigevent.mapper;

import com.it.bigevent.dom.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

//注解方式
@Mapper
public interface UserMapper {
    //根据用户名查询用户
    @Select("select * from user where username=#{username}")
    User findByUsername(String username);

    //注册用户
    @Insert("insert into user(username,password,create_time,update_time) values(#{username},#{password},now(),now()) ")
    void register(String username, String password);

    //更新用户信息
    @Insert("update user set nickname =#{nickname},email=#{email},update_time=#{updateTime} where id=#{id}")
    void update(User user);

    //更新用户头像 now() 获取当前数据库的时间
    @Insert("update user set user_pic=#{avaterUrl},update_time=now() where id=#{id}")
    void updateAvater(String avaterUrl,Integer id);
    //更新用户密码
    @Update("update user set password=#{md5String},update_time=now() where id=#{id}")
    void updatePwd(String md5String, Integer id);
}
