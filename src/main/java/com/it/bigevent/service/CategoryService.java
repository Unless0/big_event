package com.it.bigevent.service;

import com.it.bigevent.dom.Category;

import java.util.List;

public interface CategoryService {
    //新增分类
    void add(Category category);

    //查看分类列表
    List<Category> list();

    //    查看分类详情
    Category findById(int id);

    //更新分类
    void update(Category category);
//    删除分类
    void delete(int id);
}
