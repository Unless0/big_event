package com.it.bigevent.dom;

import com.it.bigevent.anno.State;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.groups.Default;
import lombok.Data;
import org.hibernate.validator.constraints.URL;

import java.sql.Date;
import java.time.LocalDateTime;

//文章实体
@Data
public class Article {
    @NotNull(groups = {Article.AddGroup.class})
    private int id; // 文章id
    @NotEmpty
    @Pattern(regexp = "^\\S{1,10}$")
    private String title; // 文章标题
    @NotEmpty
    private String content; // 文章内容
    @NotEmpty
//    @URL //存储在本地 测试用
    private String coverImg; // 文章封面

    @State
    private String state; // 文章状态 只能是已发布和草稿
    @NotNull(groups = {Article.AddGroup.class})
    private Integer categoryId; // 分类id category_id
    private Integer createUser; // 创建人id create_user
    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间

    //    校验分组
    public interface AddGroup extends Default {


    }

    public interface UpdateGroup extends Default {

    }

}
