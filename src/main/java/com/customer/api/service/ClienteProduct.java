package com.customer.api.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.customer.api.dto.out.DtoProductOut;

@FeignClient(name = "api-product", url = "http://localhost:8080") 
public interface ClienteProduct {

    @GetMapping("/product/{id}")
    ResponseEntity<DtoProductOut> getProduct(@PathVariable("id") Integer id);
}