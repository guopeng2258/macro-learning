package com.perry.macro.service;

import com.perry.macro.bo.AdminUserDetails;
import com.perry.macro.bo.UmsResource;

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
