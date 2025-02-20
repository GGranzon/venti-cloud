package cn.ttdgg.order;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;

@SpringBootTest
public class LoadBalanceTest {

    @Resource
    LoadBalancerClient loadBalancerClient;

    @Test
    public void testLoadBalance() {
        ServiceInstance instance = loadBalancerClient.choose("service-product");
        System.out.println(instance.getHost() + ":" + instance.getPort());

        instance = loadBalancerClient.choose("service-product");
        System.out.println(instance.getHost() + ":" + instance.getPort());

        instance = loadBalancerClient.choose("service-product");
        System.out.println(instance.getHost() + ":" + instance.getPort());

        instance = loadBalancerClient.choose("service-product");
        System.out.println(instance.getHost() + ":" + instance.getPort());

        instance = loadBalancerClient.choose("service-product");
        System.out.println(instance.getHost() + ":" + instance.getPort());

        instance = loadBalancerClient.choose("service-product");
        System.out.println(instance.getHost() + ":" + instance.getPort());
    }



}
