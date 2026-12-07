package com.ecom.www.model;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;

@Entity
@Table(indexes = {
	@Index(name = "idx_products_name", columnList = "name"),   //fast search by product name
	@Index(name = "idx_products_price", columnList = "price")  //fast filter by price range
})
public class Products implements Serializable { //Serializable so products can be stored in the Redis cache
	@Id
	int id;
	@Column
	String name;
	@Column
	int price;
	@Column
	String image;
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}
}
