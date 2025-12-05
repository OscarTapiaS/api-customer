package com.customer.api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.customer.api.dto.in.DtoCustomerCarrito;
import com.customer.api.dto.out.DtoProductOut;
import com.customer.api.entity.CartItem;
import com.customer.api.repository.RepoCustomerCarrito;
import com.customer.common.dto.ApiResponse;
import com.customer.common.mapper.MapperCustomerCarrito;
import com.customer.exception.ApiException;

@Service
public class SvcCustomerCarritoImp implements SvcCustomerCarrito {
	
	@Autowired
	RepoCustomerCarrito repo;
	
	@Autowired
	MapperCustomerCarrito mapper;
	
	@Autowired
	ClienteProduct clienteProduct; 
	
	@Override
	public ResponseEntity<ApiResponse> createCarrito(DtoCustomerCarrito in) {
		// 1. Validar producto en API Product
		DtoProductOut product;
		try {
			ResponseEntity<DtoProductOut> response = clienteProduct.getProduct(in.getProduct_id());
			product = response.getBody();
		} catch (Exception e) {
			System.err.println("Error al consultar el producto con ID " + in.getProduct_id() + ": " + e.getMessage());
			throw new ApiException(HttpStatus.NOT_FOUND, "El producto con id " + in.getProduct_id() + " no existe o no se pudo consultar.");
		}

		if (product == null) {
			throw new ApiException(HttpStatus.NOT_FOUND, "El producto no existe");
		}

		if (product.getStatus() != 1) {
			throw new ApiException(HttpStatus.BAD_REQUEST, "El producto no está activo");
		}

		// 2. Verificar existencia en carrito
		Optional<CartItem> existingItemOpt = repo.findByCustomerAndProduct(in.getCustomer_id(), in.getProduct_id());

		if (existingItemOpt.isPresent()) {
			CartItem existingItem = existingItemOpt.get();
			int newQuantity = existingItem.getCantidad() + in.getCantidad();

			if (product.getStock() < newQuantity) {
				throw new ApiException(HttpStatus.BAD_REQUEST, "Stock insuficiente. Stock actual: " + product.getStock());
			}

			existingItem.setCantidad(newQuantity);
			existingItem.setPrice(product.getPrice());
			repo.save(existingItem);
			return new ResponseEntity<>(new ApiResponse("Cantidad actualizada en el carrito"), HttpStatus.OK);

		} else {
			if (product.getStock() < in.getCantidad()) {
				throw new ApiException(HttpStatus.BAD_REQUEST, "Stock insuficiente. Stock actual: " + product.getStock());
			}

			CartItem cartItem = mapper.fromDto(in);
			cartItem.setPrice(product.getPrice());
			cartItem.setProducto(product.getProduct());
			
			repo.save(cartItem);
			return new ResponseEntity<>(new ApiResponse("Producto agregado al carrito"), HttpStatus.CREATED);
		}
	}
	
	@Override
	public ResponseEntity<List<CartItem>> getCartItemsByCustomer(Integer customer_id) {
		return new ResponseEntity<>(repo.findByCustomerId(customer_id), HttpStatus.OK);
	}

	@Override
	public ResponseEntity<ApiResponse> deleteCartItem(Integer id) {
		if (repo.existsById(id)) {
			repo.deleteById(id);
			return new ResponseEntity<>(new ApiResponse("Artículo eliminado del carrito"), HttpStatus.OK);
		} else {
			throw new ApiException(HttpStatus.NOT_FOUND, "El artículo del carrito no existe");
		}
	}

	@Override
	public ResponseEntity<ApiResponse> clearCart(Integer customer_id) {
		
		repo.deleteByCustomerId(customer_id);
		return new ResponseEntity<>(new ApiResponse("Carrito vaciado correctamente"), HttpStatus.OK);
	}
}
