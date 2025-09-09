package com.codgnan.service;

import java.util.List;

import com.codegnan.Exception.ProductNotFoundException;
import com.codegnan.dao.ProductDao;
import com.codegnan.dao.ProductDaoImpl;
import com.codegnan.dto.Product;
 
public class ProductServiceImpl implements ProductService{
ProductDao productDao=new ProductDaoImpl();
	public void addProduct(Product product) {
		productDao.save(product);
		System.out.println("Product added succesfully: " +product);	
	}

	
	public List<Product> getAll() {
		
		return productDao.findAll();
	}

	
	public Product getById(int id) throws ProductNotFoundException {
		
		return productDao.findById(id);
	}

	
	public Product updateid(Product product) throws ProductNotFoundException {
		// TODO Auto-generated method stub
		return productDao.update(product);
	}

	
	public void removeById(int id) throws ProductNotFoundException {
		// TODO Auto-generated method stub
		productDao.deleteById(id);
		System.out.println("Product deleted succ succesfully: " +id);
		
	}
	
}
