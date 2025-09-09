package com.codgnan.service;

import java.util.List;

import com.codegnan.Exception.ProductNotFoundException;
import com.codegnan.dto.Product;

public interface ProductService {
		public void addProduct(Product product);
		
		public List<Product> getAll();
		
		public Product getById(int id)throws ProductNotFoundException;
		
		public Product updateid(Product product)throws ProductNotFoundException;
		
		public void removeById(int id) throws ProductNotFoundException;
	}

