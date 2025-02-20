package cn.ttdgg.order.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
// springboot 的自动绑定功能可以批量读取 nacos 的配置中心配置，而且自动刷新 (推荐)
@ConfigurationProperties(prefix = "order")
public class OrderProperties {

    private String timeout;

    private String autoConfirm;

}
