package cn.ttdgg.order.service;

import cn.ttdgg.order.bean.Order;

public interface OrderService {

    Order createOrder(Long productId,Long userId);

}
