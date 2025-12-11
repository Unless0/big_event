package com.it.bigevent.dom;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.groups.Default;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Category {
    @NotNull(groups = Update.class)
    private Integer id; // 分类id

    //    @NotEmpty(groups = {Add.class, Update.class})
    @NotEmpty
    private String categoryName; // 分类名称

    //    @NotEmpty(groups = {Add.class, Update.class})
    @NotEmpty
    private String categoryAlias; // 分类别名

    private Integer createUser; // 用户id

    // 把2025-02-20T20:09:49 这种格式转换成2025-02-20 20:09:49
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime; // 创建时间

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime; // 更新时间

    /**
     * 定义校验分组
     * Add: 添加分组
     * Update: 修改分组
     * 如果某个校验项没有指定分组，则默认属于Default分组
     * 分组之间可以继承，A extends B ，那么A就拥有B的校验规则
     * 当某个校验项需要同时属于多个分组时，可以使用groups = {A.class, B.class} 或可以使用继承实现
     * <p>
     * 现在该实体类中的校验规则中，除了指定分组的id校验规则，其他校验规则都默认属于Default分组
     * 即Add  extends Default 和 Update extends Default 都拥有了校验项categoryName，categoryAlias，
     */


    public interface Add extends Default {
    }

    public interface Update extends Default {
    }
}