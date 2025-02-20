package cn.ttdgg.order.service.imp;
import java.math.BigDecimal;
import java.util.List;

import cn.ttdgg.order.bean.Order;
import cn.ttdgg.order.feign.ProductFeignClient;
import cn.ttdgg.order.service.OrderService;
import cn.ttdgg.product.bean.Product;
import com.alibaba.csp.sentinel.Entry;
import com.alibaba.csp.sentinel.SphU;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Service
public class OrderServiceImpl implements OrderService {

    @Resource
    RestTemplate restTemplate;

    @Resource
    DiscoveryClient discoveryClient;

    @Resource
    LoadBalancerClient loadBalancerClient;

    @Resource
    ProductFeignClient productFeignClient;

    @SentinelResource(value = "createOrder",blockHandler = "createOrderFallback")
    @Override
    public Order createOrder(Long productId, Long userId) {
//        Product product = getProductFromRemote(productId);
//        Product product = getProductFromRemoteWithLoadBalance(productId);
        Product product = productFeignClient.getProductById(productId);
        Order order = new Order();
        order.setId(1L);
        BigDecimal total = product.getPrice().multiply(new BigDecimal(product.getNum()));
        //todo 总金额需要根据商品计算
        order.setTotalAmount(total);
        order.setUserId(userId);
        order.setNickName("张三");
        order.setAddress("尚硅谷");
        order.setProductList(List.of(product));

        // SphU.entry("createOrder") 硬编码方式进行限流
//        try (Entry entry = SphU.entry("resourceName")){
//            //被保护的业务逻辑
//        }catch (BlockException e) {
//            //资源访问阻止，被限流或降级
//        }

        return order;
    }

    //sentinel 兜底回调
    public Order createOrderFallback(Long productId, Long userId, BlockException e) {
        Order order = new Order();
        order.setId(0L);
        order.setTotalAmount(new BigDecimal("0"));
        order.setUserId(userId);
        order.setNickName("未知用户");
        order.setAddress("异常信息：" + e.getClass());

        return order;
    }

    // 第一版 获取商品服务信息，远程调用
    private Product getProductFromRemote(Long productId) {
        // 1、获取商品服务所在的所有机器 IP 和 port
        List<ServiceInstance> instances = discoveryClient.getInstances("service-product");
        ServiceInstance serviceInstance = instances.get(0);
        // http://127.0.0.1:9000/product/1
        String url = "http://" + serviceInstance.getHost() + ":" + serviceInstance.getPort() + "/product/" + productId;

        log.info("远程请求:{}",url);
        return restTemplate.getForObject(url, Product.class);
    }

    //第二版 通过 loadBalancerClient 负载均衡远程调用
    private Product getProductFromRemoteWithLoadBalance(Long productId) {
        // 1、获取商品服务所在的所有机器 IP 和 port
        ServiceInstance instance = loadBalancerClient.choose("service-product");
        String url = "http://" + instance.getHost() + ":" + instance.getPort() + "/product/" + productId;

        log.info("远程请求:{}",url);
        return restTemplate.getForObject(url, Product.class);
    }

    //第三版 通过 restTemplate 加注解 负载均衡远程调用
    public Product getProductFromRemoteWithLoadBalance2(Long productId) {
        // restTemplate 负载均衡自动替换 service-product 为服务 IP + port
        String url = "http://service-product/product/" + productId;
        return restTemplate.getForObject(url, Product.class);
    }



}
