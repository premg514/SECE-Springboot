package com.ecom.www.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.ecom.www.exception.ProductAlreadyExistsException;
import com.ecom.www.exception.ProductNotFoundException;
import com.ecom.www.model.Products;
import com.ecom.www.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	ProductRepository repo;

	//get all the stored products
	@Cacheable("products") //first call reads MySQL and saves the list in Redis, next calls read from Redis
	public List<Products> getProducts() {
		return repo.findAll();
	}

	//search products whose name starts with the given text (uses the name index)
	public List<Products> searchByName(String name) {
		return repo.findByNameStartingWith(name);
	}

	//get products between min and max price (uses the price index)
	public List<Products> getByPriceRange(int min, int max) {
		return repo.findByPriceBetween(min, max);
	}

	//store a product
	@CacheEvict(value = "products", allEntries = true) //product list changed, so clear the old cached list
	public String storeProduct(Products product) {
		//without this check, save() would silently overwrite the existing product
		if (repo.existsById(product.getId())) {
			throw new ProductAlreadyExistsException(product.getId());
		}
		repo.save(product);
		return "product is stored";
	}

	//update an existing product
	@CacheEvict(value = "products", allEntries = true) //clear the cache so users see the updated product
	public String updateProduct(int id, Products updatedProduct) {
		Products oldProduct = repo.findById(id)
				.orElseThrow(() -> new ProductNotFoundException(id));
		oldProduct.setName(updatedProduct.getName());
		oldProduct.setPrice(updatedProduct.getPrice());
		oldProduct.setImage(updatedProduct.getImage());
		repo.save(oldProduct);
		return "product is updated";
	}

	//delete a product
	@CacheEvict(value = "products", allEntries = true) //clear the cache so the deleted product is not shown
	public String deleteProduct(int id) {
		//deleteById() does nothing if the id is missing, so check first
		if (!repo.existsById(id)) {
			throw new ProductNotFoundException(id);
		}
		repo.deleteById(id);
		return "deleted";
	}
}
