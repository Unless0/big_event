package com.it.bigevent.mapper;

import com.it.bigevent.dom.Category;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface CategoryMapper {
    //    新增类别
    @Insert("insert into category(category_name,category_alias,create_user,create_time,update_time) " +
            "values(#{categoryName},#{categoryAlias},#{createUser},#{createTime},#{updateTime})")
    void add(Category category);

    //查询该用户创建的分类列表
    @Select("select * from category where create_user=#{userId}")
    List<Category> list(Integer userId);

    //根据id查询分类
    @Select("select * from category where id=#{id}")
    Category findById(int id);

    @Update("update category set category_name=#{categoryName},category_alias=#{categoryAlias},update_time=#{updateTime} where id=#{id}")
    int update(Category category);

    //    删除分类
    @Update("delete from category where id=#{id}")
    void delete(int id);
}
