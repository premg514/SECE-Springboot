package com.ecom.www.exception;

//Thrown when trying to store a product whose id is already used
public class ProductAlreadyExistsException extends RuntimeException {

	public ProductAlreadyExistsException(int id) {
		super("product with id " + id + " already exists");
	}
}
