package com.perry.monolith.domain;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 后台资源表
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Builder
public class UmsResource{

    private Long id;

    private Date createTime;

    private String name;

    private String url;

    private String description;

    private Long categoryId;

}
