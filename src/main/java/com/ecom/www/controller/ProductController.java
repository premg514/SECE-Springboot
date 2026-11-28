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
import org.springframework.web.bind.annotation.RestController;

import com.ecom.www.model.Products;
import com.ecom.www.repository.ProductRepository;

@RestController
@CrossOrigin(origins = "http://localhost:5173") //From this client only will allow to access apis
public class ProductController {
	
	@Autowired
	ProductRepository repo;
	
	//get the stored data
	@GetMapping("/products")
	public List<Products> getProducts() {
		return repo.findAll();
	}
	
	//Store the data
	@PostMapping("/products")
	public String storeProducts(@RequestBody Products product) {
		repo.save(product);
		return "product is stored";
	}
	
	//Update the data
	@PutMapping("/products/{id}")
	public String updateProduct(@PathVariable int id,@RequestBody Products updatedProduct) {
		Products oldProduct = repo.findById(id).orElse(null);
		if(oldProduct==null) {
			return "product is not existed";
		}
		oldProduct.setName(updatedProduct.getName());
		oldProduct.setPrice(updatedProduct.getPrice());
		oldProduct.setImage(updatedProduct.getImage());
		repo.save(oldProduct);
		return "product is updated";
	}
	
	//delete the data
	@DeleteMapping("/products/{id}")
	public String deleteProduct(@PathVariable int id) {
		repo.deleteById(id);
		return "deleted";
	}
	
}


//CRUD
//C: Create (storing the data) -> POST - Pending
//R: Read (Retrieve the data) -> GET - Completed
//U: Update (update the existed data) -> PUT
//D: Delete (delete the existed data) -> DELETE





