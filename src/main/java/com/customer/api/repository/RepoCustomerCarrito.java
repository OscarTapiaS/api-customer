package com.customer.api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.customer.api.entity.CartItem;

@Repository
public interface RepoCustomerCarrito extends JpaRepository<CartItem, Integer> {

    // Spring ahora buscará correctamente el campo 'customerId'
    List<CartItem> findByCustomerId(Integer customerId);

    // Consulta JPQL actualizada para usar los nombres de la clase Java
    @Query("SELECT c FROM CartItem c WHERE c.customerId = :customer_id AND c.productId = :product_id")
    Optional<CartItem> findByCustomerAndProduct(@Param("customer_id") Integer customerId, @Param("product_id") Integer productId);

    @Modifying
    @Transactional
    @Query("DELETE FROM CartItem c WHERE c.customerId = :customer_id")
    void deleteByCustomerId(@Param("customer_id") Integer customerId);
}