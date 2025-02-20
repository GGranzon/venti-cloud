package cn.ttdgg.order.interceptor;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.stereotype.Component;

/**
 * 为发送短信服务，提供一个请求拦截器，在请求头中添加 Authorization
 */
@Component
public class SmsRequestInterceptor implements RequestInterceptor {


    @Override
    public void apply(RequestTemplate requestTemplate) {
        String appcode = "2b9b5e1b27e740729a21d9831d216dc5";
        String authorization = "APPCODE " + appcode;
        requestTemplate.header("Authorization", authorization);
    }

}
