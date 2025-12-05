package com.customer.api.service;

import org.springframework.beans.factory.ObjectFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import jakarta.servlet.http.HttpServletRequest;

@Component
public class FeignAuthInterceptor implements RequestInterceptor {

    @Autowired
    private ObjectFactory<HttpServletRequest> requestFactory;

    @Override
    public void apply(RequestTemplate template) {
        try {
            HttpServletRequest request = requestFactory.getObject();
            String token = request.getHeader("Authorization");

            if (token != null && !token.isBlank()) {
                template.header("Authorization", token);
            }
        } catch (Exception e) {
            
            System.out.println("No se pudo obtener el token para la petición Feign");
        }
    }
}