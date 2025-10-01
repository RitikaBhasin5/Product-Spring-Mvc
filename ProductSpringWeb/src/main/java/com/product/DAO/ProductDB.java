package com.product.DAO;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.product.entity.Product;

@Repository
public interface ProductDB extends JpaRepository<Product, Integer>{
	Product findByName(String name);
}
