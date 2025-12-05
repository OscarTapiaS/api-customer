package com.customer.api.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.customer.api.dto.in.DtoCustomerCarrito;
import com.customer.api.entity.CartItem;
import com.customer.common.dto.ApiResponse;

public interface SvcCustomerCarrito {
	
	public ResponseEntity<ApiResponse> createCarrito(DtoCustomerCarrito id);
	public ResponseEntity<List<CartItem>> getCartItemsByCustomer(Integer customer_id);
}
