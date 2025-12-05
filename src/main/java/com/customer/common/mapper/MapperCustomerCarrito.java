package com.customer.common.mapper;

import org.springframework.stereotype.Service;

import com.customer.api.dto.in.DtoCustomerCarrito;
import com.customer.api.entity.CartItem;

@Service
public class MapperCustomerCarrito {

    public CartItem fromDto(DtoCustomerCarrito dto) {
        CartItem cartItem = new CartItem();
       
        cartItem.setCustomerId(dto.getCustomer_id());
        cartItem.setProductId(dto.getProduct_id());
        cartItem.setProducto(dto.getProducto());
        cartItem.setCantidad(dto.getCantidad());

        return cartItem;
    }
}