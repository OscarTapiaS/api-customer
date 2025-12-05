package com.customer.api.entity;


import jakarta.persistence.Column;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "cart_item")
public class CartItem {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "cart_item_id")
	private Integer cartItem_id;
	
	@Column(name = "customer_id")
	private Integer customer_id;
	
	@Column(name = "product_id")
	@JsonProperty("product_id")
    private Integer product_id;

	@Column(name = "producto")
	private String producto;
	
	@Column(name = "cantidad")
    private Integer cantidad;

	
	public Integer getCartItem_id() {
		return cartItem_id;
	}

	public void setCartItem_id(Integer cartItem_id) {
		this.cartItem_id = cartItem_id;
	}

	public String getProducto() {
		return producto;
	}

	public void setProducto(String producto) {
		this.producto = producto;
	}

	public Integer getCantidad() {
		return cantidad;
	}

	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
	}
	
	public Integer getCustomer_id() {
		return customer_id;
	}

	public void setCustomer_id(Integer customer_id) {
		this.customer_id = customer_id;
	}
	
	@JsonProperty("product_id")
	public Integer getProductId() {
        return product_id;
    }
    
	@JsonProperty("product_id")
    public void setProductId(Integer product_id) {
        this.product_id = product_id;
    }

}
