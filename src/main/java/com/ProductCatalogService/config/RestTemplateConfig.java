package com.ProductCatalogService.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;


@Configuration
public class RestTemplateConfig {
    private RestTemplate restTemplate;

    @Bean
    public RestTemplate createRestTemplate(){
        restTemplate = new RestTemplate();
        return restTemplate;
    }
}
