package com.codegnan.controller;

import com.codegnan.Exception.ProductNotFoundException;
import com.codegnan.dto.Product;
import com.codgnan.service.ProductService;
import com.codgnan.service.ProductServiceImpl;

public class ProductManagement {

	public static void main(String[] args) throws ProductNotFoundException {
		ProductService productDao1=new ProductServiceImpl();
		productDao1.addProduct(new Product("soap", 456, 56.5));
		productDao1.addProduct(new Product("brush", 424, 50));
		productDao1.addProduct(new Product("plate", 458, 600));
		productDao1.addProduct(new Product("shoue", 453, 500));
		productDao1.addProduct(new Product("lays", 489, 500));
		
		System.out.println("Get all products");
		for(Product product : productDao1.getAll()) {
			System.out.println(product);
		}
		try {
        Product product=productDao1.getById(456);
        System.out.println("Found : "+product);	
	}catch(ProductNotFoundException e) {
		e.printStackTrace();
	}
		try {
		Product updated=productDao1.updateid(new Product("soap", 456, 56.5));
		System.out.println("updateed product "+updated);
		}
		catch(ProductNotFoundException e) {
			e.printStackTrace();
		}
		try {
		System.out.println("Delete with id 111");
		productDao1.removeById(111);
		}
		catch(ProductNotFoundException e) {
			e.printStackTrace();
		}
}
}