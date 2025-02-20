package cn.ttdgg.order.feign;

import feign.Param;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(value = "smsSent-client", url = "https://gyytz.market.alicloudapi.com")
public interface SmsFeignClient {

    @PostMapping("/sms/smsSend")
    String sendSms(
//                    @RequestHeader("Authorization") String authorization,
                    @RequestParam ("mobile") String mobile,
                   @RequestParam("templateId") String templateId,
                   @RequestParam("smsSignId") String smsSignId,
                   @RequestParam("param") String param
                   );


}
