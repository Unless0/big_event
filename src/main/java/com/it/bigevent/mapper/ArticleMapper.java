package com.it.bigevent.mapper;

import com.it.bigevent.dom.Article;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ArticleMapper {
    //    新增
    @Insert("INSERT INTO article (title, content, cover_img, state, category_id, create_user, create_time, update_time) " +
            "VALUES (#{title}, #{content}, #{coverImg}, #{state}, #{categoryId}, #{createUser}, #{createTime}, #{updateTime})")
    void add(Article article);

    //分页查询
    List<Article> list(Integer userId, Integer categoryId, String state);

    //文章详情
    @Select("SELECT * FROM article WHERE id = #{id} ")
    Article detail(Integer id);

    @Delete("DELETE FROM article WHERE id = #{id}")
    void delete(Integer id);

    @Update("UPDATE article SET title = #{title}, content = #{content}, cover_img = #{coverImg}, state = #{state}, category_id = #{categoryId}, update_time = #{updateTime} WHERE id = #{id}")
    void update(Article article);
}
