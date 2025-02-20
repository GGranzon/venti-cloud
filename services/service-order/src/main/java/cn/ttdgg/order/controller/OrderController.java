package cn.ttdgg.order.controller;

import cn.ttdgg.order.bean.Order;
import cn.ttdgg.order.properties.OrderProperties;
import cn.ttdgg.order.service.OrderService;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

//用于自动刷新 配置中心配置值
//@RefreshScope
//@RequestMapping("/api/order")
@RestController
public class OrderController {

    @Resource
    private OrderService orderService;

//    @Value("${order.timeout}")
//    String orderTimeout;
//
//    @Value("${order.auto-confirm}")
//    String orderAutoConfirm;

    @Resource
    OrderProperties orderProperties;

    @GetMapping("/config")
    public String config() {
        return "orderTimeout:"+orderProperties.getTimeout()+",orderAutoConfirm:"+orderProperties.getAutoConfirm();
    }


    @GetMapping("/create")
    public Order createOrder(@RequestParam("userId") Long userId,
                             @RequestParam("productId") Long productId
                             ) {
        return orderService.createOrder(productId, userId);
    }

    @GetMapping("/seckill")
    @SentinelResource(value = "seckill-order",blockHandler = "seckillFallback")
    public Order seckill(@RequestParam(value = "userId",defaultValue = "888") Long userId,
                             @RequestParam(value = "productId",defaultValue = "1000") Long productId
    ) {
        Order order = orderService.createOrder(productId, userId);
        order.setId(Long.MAX_VALUE);
        return order;
    }

    public Order seckillFallback(Long userId, Long productId, BlockException e) {
        System.out.println("seckill 兜底回调...");
        Order order = new Order();
        order.setId(productId);
        order.setUserId(userId);
        order.setAddress("异常信息: " + e.getClass());
        return order;
    }


    @GetMapping("/writeDb")
    public String writeDb() {
        return "write success";
    }

    @GetMapping("/readDb")
    public String readDb() {
        return "readDb success";
    }


}
