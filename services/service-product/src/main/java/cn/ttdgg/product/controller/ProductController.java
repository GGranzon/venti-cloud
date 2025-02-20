package cn.ttdgg.product.controller;

import cn.ttdgg.product.bean.Product;
import cn.ttdgg.product.service.ProductService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.TimeUnit;

//@RequestMapping("/api/order")
@RestController
public class ProductController {


    @Resource
    private ProductService productService;

    @GetMapping("/product/{id}")
    public Product getProductById(@PathVariable("id") Long id) throws InterruptedException {
        System.out.println("hello");
//        int i = 10/0;
//        TimeUnit.SECONDS.sleep(2);
        return productService.getProductById(id);
    }

}
