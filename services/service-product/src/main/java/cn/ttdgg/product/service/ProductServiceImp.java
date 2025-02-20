package cn.ttdgg.product.service;
import java.math.BigDecimal;
import java.util.concurrent.TimeUnit;

import cn.ttdgg.product.bean.Product;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImp implements ProductService{
    @Override
    public Product getProductById(Long id) {
        Product product = new Product();
        product.setId(id);
        product.setPrice(new BigDecimal("99"));
        product.setProductName("苹果-" + id);
        product.setNum(1);

        return product;
    }
}
