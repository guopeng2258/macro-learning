package com.perry.monolith.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @description 文件上传返回结果
 */
@Data
@EqualsAndHashCode
public class MinioUploadDto {
    private String url;
    private String name;
}
