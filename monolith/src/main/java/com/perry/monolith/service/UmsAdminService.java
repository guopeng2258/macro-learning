package com.perry.monolith.service;

import com.perry.monolith.domain.AdminUserDetails;
import com.perry.monolith.domain.UmsResource;

import java.util.List;

/**
 * @description 后台用户管理Service
 */
public interface UmsAdminService {
    /**
     * 根据用户名获取用户信息
     */
    AdminUserDetails getAdminByUsername(String username);

    /**
     * 获取所以权限列表
     */
    List<UmsResource> getResourceList();

    /**
     * 用户名密码登录
     */
    String login(String username, String password);
}
