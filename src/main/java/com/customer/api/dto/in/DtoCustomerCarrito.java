package com.customer.api.dto.in;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class DtoCustomerCarrito {
	@JsonProperty("customer_id")
	@NotNull(message="El customer_id es obligatorio")
	private Integer customer_id;

	@JsonProperty("producto")
	@Pattern(regexp="[a-zA-ZÁÉÍÓÚáéíóúñÑ\s]*", message="El producto contiene caracteres inválidos")
	@NotNull(message="El producto es obligatorio")
	private String producto;

	@JsonProperty("cantidad")
	@NotNull(message="El cantidad es obligatorio")
	private Integer cantidad;
	
	@JsonProperty("product_id")
	private Integer product_id; 
	
	

	public Integer getCustomer_id() {
		return customer_id;
	}

	public void setCustomer_id(Integer customer_id) {
		this.customer_id = customer_id;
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
	
	public Integer getProduct_id() {
        return product_id;
    }
    
    public void setProduct_id(Integer product_id) {
        this.product_id = product_id;
    }
}
