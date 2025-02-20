package cn.ttdgg.order.feign;

import cn.ttdgg.order.feign.fallback.ProductFeignClientFallback;
import cn.ttdgg.product.bean.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(value = "service-product",fallback = ProductFeignClientFallback.class)
public interface ProductFeignClient {

    // feignClient 发送请求
    @GetMapping("/product/{id}")
    Product getProductById(@PathVariable("id") Long id);

}
