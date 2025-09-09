package com.codegnan.dao;

import java.util.List;

import com.codegnan.Exception.ProductNotFoundException;
import com.codegnan.dto.Product;

public interface ProductDao {
	public void save(Product product);
	
	public List<Product> findAll();
	
	public Product findById(int id)throws ProductNotFoundException;
	
	public Product update(Product product)throws ProductNotFoundException;
	
	public void deleteById(int id)throws ProductNotFoundException;
}
