package com.ecom.www.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecom.www.model.Products;
import com.ecom.www.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	ProductRepository repo;

	//get all the stored products
	public List<Products> getProducts() {
		return repo.findAll();
	}

	//store a product
	public String storeProduct(Products product) {
		repo.save(product);
		return "product is stored";
	}

	//update an existing product
	public String updateProduct(int id, Products updatedProduct) {
		Products oldProduct = repo.findById(id).orElse(null);
		if (oldProduct == null) {
			return "product is not existed";
		}
		oldProduct.setName(updatedProduct.getName());
		oldProduct.setPrice(updatedProduct.getPrice());
		oldProduct.setImage(updatedProduct.getImage());
		repo.save(oldProduct);
		return "product is updated";
	}

	//delete a product
	public String deleteProduct(int id) {
		repo.deleteById(id);
		return "deleted";
	}
}
