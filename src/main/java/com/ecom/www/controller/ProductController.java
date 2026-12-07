	package com.ecom.www.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecom.www.model.Products;
import com.ecom.www.service.ProductService;

@RestController
@CrossOrigin(origins = "http://localhost:5173") //From this client only will allow to access apis
public class ProductController {

	@Autowired
	ProductService service;

	//get the stored data
	@GetMapping("/products")
	public List<Products> getProducts() {
		return service.getProducts();
	}

	//search by name -> /products/search?name=pho
	@GetMapping("/products/search")
	public List<Products> searchProducts(@RequestParam String name) {
		return service.searchByName(name);
	}

	//filter by price -> /products/price?min=100&max=500
	@GetMapping("/products/price")
	public List<Products> getProductsByPrice(@RequestParam int min, @RequestParam int max) {
		return service.getByPriceRange(min, max);
	}

	//Store the data
	@PostMapping("/products")
	public String storeProducts(@RequestBody Products product) {
		return service.storeProduct(product);
	}

	//Update the data
	@PutMapping("/products/{id}")
	public String updateProduct(@PathVariable int id,@RequestBody Products updatedProduct) {
		return service.updateProduct(id, updatedProduct);
	}

	//delete the data
	@DeleteMapping("/products/{id}")
	public String deleteProduct(@PathVariable int id) {
		return service.deleteProduct(id);
	}
	
}


//CRUD
//C: Create (storing the data) -> POST - Pending
//R: Read (Retrieve the data) -> GET - Completed
//U: Update (update the existed data) -> PUT
//D: Delete (delete the existed data) -> DELETE





