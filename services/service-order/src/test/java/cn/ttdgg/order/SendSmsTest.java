package cn.ttdgg.order;

import cn.ttdgg.order.feign.SmsFeignClient;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.context.config.annotation.RefreshScope;

@SpringBootTest(classes = OrderMainApplication.class)
public class SendSmsTest {

    @Resource
    SmsFeignClient smsFeignClient;

    @Test
    void test() {
        String appcode = "2b9b5e1b27e740729a21d9831d216dc5";
        String authorization = "APPCODE " + appcode;
        String param = "**code**:520520,**minute**:999999";

        String s = smsFeignClient.sendSms("15730148545", "908e94ccf08b4476ba6c876d13f084ad", "2e65b1bb3d054466b82f0c9d125465e2",
                param);
        System.out.println(s);
    }

}
