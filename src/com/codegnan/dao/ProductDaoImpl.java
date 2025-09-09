package com.codegnan.dao;

import java.util.ArrayList;
import java.util.List;

import com.codegnan.Exception.ProductNotFoundException;
import com.codegnan.dto.Product;

public class ProductDaoImpl implements ProductDao{

	ArrayList<Product> productList=new ArrayList<>();
	public void save(Product product) {
		productList.add(product);
	}
	public List<Product> findAll() {
		return productList;
	}

	
	public Product findById(int id) throws ProductNotFoundException {
		for(Product e:productList) {
			if(e.getId()==id) {
				return e;
			}
		}
		throw new ProductNotFoundException("product with id : "+id+"Not found");
	}

	
	public Product update(Product product) throws ProductNotFoundException {
		for(int i=0;i<productList.size();i++) {
			if(productList.get(i).getId()==product.getId()) {
				productList.set(i, product);
				return product;
			}
		}
		throw new ProductNotFoundException("product with id : "+product+"Not found");
		
	}

	@Override
	public void deleteById(int id) throws ProductNotFoundException {
		boolean found=false;
		for(int i=0;i<productList.size();i++) {
			if(productList.get(i).getId()==id) {
				productList.remove(i);
				found=true;
				break;
			}
		}
		if(!found)
		throw new ProductNotFoundException("product with id : "+id+"Not found");
	}

}
