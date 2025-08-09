package com.gabrielle.quiz.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient triviaWebClient(){
        return WebClient.builder()
                .baseUrl("https://opentdb.com/api.php")
                .build();
    }
}
