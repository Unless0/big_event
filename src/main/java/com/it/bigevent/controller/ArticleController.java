package com.it.bigevent.controller;

import com.it.bigevent.dom.Article;
import com.it.bigevent.dom.PageBean;
import com.it.bigevent.dom.Result;
import com.it.bigevent.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/article")
public class ArticleController {
    @Autowired
    private ArticleService articleService;

    @PostMapping()
    public Result add(@RequestBody @Validated Article article) {
        articleService.add(article);
        return Result.success();
    }

    @GetMapping()   //@RequestParam(required = false) 表示该参数不是必须的
    public Result<PageBean<Article>> list(Integer pageNum, Integer pageSize, @RequestParam(required = false) Integer categoryId, @RequestParam(required = false) String state) {
        PageBean pb = articleService.list(pageNum, pageSize, categoryId, state);
        return Result.success(pb);

    }

    @GetMapping("/detail")
    public Result<Article> detail(Integer id) {
        Article artical = articleService.detail(id);
        return Result.success(artical);
    }
    @DeleteMapping()
    public Result delete(Integer id) {
        articleService.delete(id);
        return Result.success();
    }

    @PutMapping()
    public Result update(@RequestBody @Validated(value = {Article.UpdateGroup.class}) Article article) {
        articleService.update(article);
        return Result.success();
    }

}
