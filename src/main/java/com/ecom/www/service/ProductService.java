package com.ecom.www.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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
	public List<Products> getProducts() {
		return repo.findAll();
	}

	//store a product
	public String storeProduct(Products product) {
		//without this check, save() would silently overwrite the existing product
		if (repo.existsById(product.getId())) {
			throw new ProductAlreadyExistsException(product.getId());
		}
		repo.save(product);
		return "product is stored";
	}

	//update an existing product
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
	public String deleteProduct(int id) {
		//deleteById() does nothing if the id is missing, so check first
		if (!repo.existsById(id)) {
			throw new ProductNotFoundException(id);
		}
		repo.deleteById(id);
		return "deleted";
	}
}
