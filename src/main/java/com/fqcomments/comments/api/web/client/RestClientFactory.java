package com.fqcomments.comments.api.web.client;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.time.Duration;

@Component
@RequiredArgsConstructor
public class RestClientFactory {

 private final RestClient.Builder builder;

    public RestClient moderationRestClient(){
        return  builder.baseUrl("http://localhost:8081")
                .requestFactory(generateClientHttpRequest())
                .defaultStatusHandler(HttpStatusCode::isError,(request,response)->{
                    throw new ModerationClientBadGatewayExpection();
                } )
                .build();
    }

    private ClientHttpRequestFactory generateClientHttpRequest(){
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofSeconds(3));
        factory.setReadTimeout(Duration.ofSeconds(5));

        return factory;
    }
}
