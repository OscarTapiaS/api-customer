package com.customer.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.customer.api.entity.CartItem;

public interface RepoCustomerCarrito extends JpaRepository<CartItem,Integer> {
	
	/*
	 * Metodo para obtener la imagen requerida
	 * @param product_id, el identificador de la imagen del producto
	 * */
	@Query(value = "SELECT * FROM cart_item WHERE cart_item_id = :cart_item_id", nativeQuery = true)
	CartItem findByProduct_id(@Param("cart_item_id") Integer cart_item_id);
	
	/*
	 * Metodo para obtener las imagenes relacionadas a un producto
	 * @param product_id, el identificador de la imagen del producto
	 * */
	@Query(value="SELECT * FROM cart_item WHERE customer_id = :customer_id",nativeQuery=true) 
    List<CartItem> findAllProducts(Integer customer_id);
	
	
	
	@Query(value = "SELECT * FROM cart_item WHERE customer_id = :customer_id", nativeQuery = true)
	List<CartItem> findByCustomer_id(@Param("customer_id") Integer customer_id);	
	
	
}
