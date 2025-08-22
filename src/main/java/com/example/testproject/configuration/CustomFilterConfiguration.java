package com.example.testproject.configuration;

import com.example.testproject.filter.AuthenticationFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CustomFilterConfiguration {

    @Bean
    public FilterRegistrationBean<AuthenticationFilter> authenticationFilterRegistration() {
        FilterRegistrationBean<AuthenticationFilter> authFilterBean = new FilterRegistrationBean<>();
        authFilterBean.setFilter(new AuthenticationFilter());
        authFilterBean.addUrlPatterns("/*");
        return authFilterBean;
    }
}
