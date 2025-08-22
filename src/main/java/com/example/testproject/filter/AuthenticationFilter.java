package com.example.testproject.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpMethod;

import java.io.IOException;


public class AuthenticationFilter implements Filter {


    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest servletRequest,
                         ServletResponse servletResponse,
                         FilterChain filterChain) throws IOException, ServletException {
        System.out.println("Filtering the http request for authentication...");
        if(servletRequest instanceof HttpServletRequest) {
            System.out.println("HTTP request coming through..");
            HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;

            if(httpServletRequest.getMethod().equals(HttpMethod.GET.name())) {
                System.out.println("GET request invoked");
            } else if(httpServletRequest.getMethod().equals(HttpMethod.POST.name())) {
                System.out.println("POST method invoked");
            }
            filterChain.doFilter(servletRequest, servletResponse);
        }
    }

    @Override
    public void destroy() {
        System.out.println("Authentication filter is going to be destroyed");
        Filter.super.destroy();
    }
}
