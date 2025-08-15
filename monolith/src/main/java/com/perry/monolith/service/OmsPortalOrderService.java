package com.perry.monolith.service;

import com.perry.monolith.common.api.CommonResult;
import com.perry.monolith.dto.OrderParam;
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
