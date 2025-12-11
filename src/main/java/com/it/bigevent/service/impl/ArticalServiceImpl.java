package com.it.bigevent.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.it.bigevent.dom.Article;
import com.it.bigevent.dom.PageBean;
import com.it.bigevent.mapper.ArticleMapper;
import com.it.bigevent.service.ArticleService;
import com.it.bigevent.utils.ThreadLocalUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class ArticalServiceImpl implements ArticleService {
    @Autowired
    private ArticleMapper articalMapper;

    @Override
    public void add(Article article) {
//        补充属性值
        article.setCreateTime(LocalDateTime.now());
        article.setUpdateTime(LocalDateTime.now());
        Map<String, Object> map = ThreadLocalUtil.get();
        Integer userId = (Integer) map.get("id");
        article.setCreateUser(userId);

        articalMapper.add(article);
    }

    @Override
    public PageBean list(Integer pageNum, Integer pageSize, Integer categoryId, String state) {
//        1.创建PageBean对象
        PageBean pageBean = new PageBean();
//        2.开启分页查询 pagehelper插件
        PageHelper.startPage(pageNum, pageSize);
//        3.调用mapper
        Map<String, Object> map = ThreadLocalUtil.get();//        获取当前登录用户id
        Integer userId = (Integer) map.get("id");
        List<Article> as = articalMapper.list(userId, categoryId, state);
//        强转的目的Page提供了方法，可以获取PageHelper分页查询后，得到总记录条数和当前分页数据
        Page<Article> page = (Page<Article>) as;

        //        4.封装数据 到PageBean对象
        pageBean.setTotal(page.getTotal());
        pageBean.setItems(page.getResult());
        //        5.返回PageBean对象
        return pageBean;
    }

    @Override
    public Article detail(Integer id) {
        return articalMapper.detail(id);
    }

    @Override
    public void delete(Integer id) {
        articalMapper.delete(id);
    }

    @Override
    public void update(Article article) {
//       补充属性
        article.setUpdateTime(LocalDateTime.now());
        articalMapper.update(article);
    }
}
