package com.customer.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.customer.api.dto.in.DtoCustomerCarrito;
import com.customer.api.entity.CartItem;
import com.customer.api.service.SvcCustomerCarrito;
import com.customer.common.dto.ApiResponse;
import com.customer.exception.ApiException;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/cart-item")
@Tag(name = "Customer", description = "Administración de clientes")
public class CrtlCustomerCarrito {
	
	@Autowired
	SvcCustomerCarrito svc;
	
	@GetMapping("/{customer_id}")
	public ResponseEntity<List<CartItem>> getCartItems(@PathVariable("customer_id") Integer customer_id) {
		return svc.getCartItemsByCustomer(customer_id);
	}
	
	@PostMapping
	public ResponseEntity<ApiResponse> createCartItem(@Valid @RequestBody DtoCustomerCarrito in, BindingResult bindingResult){
		if (bindingResult.hasErrors())
			throw new ApiException(HttpStatus.BAD_REQUEST, bindingResult.getFieldError().getDefaultMessage());

		return svc.createCarrito(in);
	}
}
