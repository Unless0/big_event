package com.it.bigevent.service;

import com.it.bigevent.dom.Article;
import com.it.bigevent.dom.PageBean;

public interface ArticleService {
    //    新增文章
    void add(Article article);

    //条件分页列表查询
    PageBean list(Integer pageNum, Integer pageSize, Integer categoryId, String state);

    //查询文章详情
    Article detail(Integer id);

    //删除文章
    void delete(Integer id);
//更新文章
    void update(Article article);
}
