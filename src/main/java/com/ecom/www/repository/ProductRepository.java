package com.ecom.www.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecom.www.model.Products;

public interface ProductRepository extends JpaRepository<Products, Integer> {

}
