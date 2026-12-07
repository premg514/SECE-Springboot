package com.ecom.www.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecom.www.model.Products;

public interface ProductRepository extends JpaRepository<Products, Integer> {

	//WHERE name LIKE 'abc%' -> uses idx_products_name
	List<Products> findByNameStartingWith(String name);

	//WHERE price BETWEEN min AND max -> uses idx_products_price
	List<Products> findByPriceBetween(int min, int max);

}
