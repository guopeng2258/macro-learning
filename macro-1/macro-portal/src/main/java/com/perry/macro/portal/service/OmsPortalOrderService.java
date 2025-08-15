package com.perry.macro.portal.service;

import com.perry.macro.common.api.CommonResult;
import com.perry.macro.portal.dto.OrderParam;
import org.springframework.transaction.annotation.Transactional;

/**
 * @description 前台订单管理Service
 */
public interface OmsPortalOrderService {

    /**
     * 根据提交信息生成订单
     */
    @Transactional
    CommonResult generateOrder(OrderParam orderParam);

    /**
     * 取消单个超时订单
     */
    @Transactional
    void cancelOrder(Long orderId);
}
