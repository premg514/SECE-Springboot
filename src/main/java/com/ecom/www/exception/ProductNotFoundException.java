package com.ecom.www.exception;

//Thrown when a product with the given id is not in the database
public class ProductNotFoundException extends RuntimeException {

	public ProductNotFoundException(int id) {
		super("product with id " + id + " is not found");
	}
}
