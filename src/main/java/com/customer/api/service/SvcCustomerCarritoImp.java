package com.customer.api.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.customer.api.dto.in.DtoCustomerCarrito;
import com.customer.api.entity.CartItem;
import com.customer.api.repository.RepoCustomerCarrito;
import com.customer.common.dto.ApiResponse;
import com.customer.common.mapper.MapperCustomerCarrito;
import com.customer.exception.ApiException;
import com.customer.exception.DBAccessException;

@Service
public class SvcCustomerCarritoImp  implements SvcCustomerCarrito{
	
	@Autowired
	RepoCustomerCarrito repo;
	
	@Autowired
	MapperCustomerCarrito mapper;
	
	@Override
	public ResponseEntity<ApiResponse> createCarrito(DtoCustomerCarrito in) {
		try {
			CartItem cartItem = mapper.fromDto(in);
			repo.save(cartItem);
			return new ResponseEntity<>(new ApiResponse("El cliente ha sido registrado"), HttpStatus.CREATED);
		}catch (DataAccessException e) {
			if (e.getLocalizedMessage().contains("fk_customerCarrito_customerId"))
				throw new ApiException(HttpStatus.NOT_FOUND, "El id de región no existe");

			throw new DBAccessException(e);
		}
	}
	
	@Override
	public ResponseEntity<List<CartItem>> getCartItemsByCustomer(Integer customer_id) {
		List<CartItem> cartItems = repo.findByCustomer_id(customer_id);
		return new ResponseEntity<>(cartItems, HttpStatus.OK);
	}

}
