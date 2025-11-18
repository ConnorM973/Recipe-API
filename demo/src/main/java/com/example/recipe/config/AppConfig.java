package com.example.recipe.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class AppConfig {

    // Defines a bean of type String, injected with the value from application.properties (app.name).
    // This allows you to inject the application name wherever needed in your app.
    @Bean
    public String appName(@Value("${app.name}") String appName) {
        return appName;
    }
}
