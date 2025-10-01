package com.product.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.product.DAO.ProductDB;
import com.product.entity.Product;

@Service
public class ProductService {
	
	@Autowired
	ProductDB db;
	
	public void addProduct(Product p) {
		//prod.add(p);
		db.save(p);
		
	}   
	
	public List<Product> getAllProducts() {
		
		return db.findAll();
	}
	
	public Product getProduct(String name) {
		return db.findByName(name);
	}

/*	public void show() {
		// TODO Auto-generated method stub
		
	}*/
	
/*	public List<Product> getProductWithText(String text) {
		String str = text.toLowerCase();
		List<Product> prods = new ArrayList<>();
		for(Product p : prod) {
			String name = p.getName().toLowerCase();
			String type = p.getType().toLowerCase();
			String place = p.getPlace().toLowerCase();
			
			if(name.contains(str) || type.contains(str) || place.contains(str)) {
				prods.add(p);
			}
		}
		return prods;
	}
	
	public List<Product> getProductWithPlace(String places) {
		String str = places.toLowerCase();
		List<Product> prods = new ArrayList<>();
		for(Product p : prod) {
			String place = p.getPlace().toLowerCase();
			if(place.contains(str)) {
				prods.add(p);
			}
		}
		return prods;
	}
	
	public List<Product> getProductInWarranty(int n) {
		
		List<Product> prods = new ArrayList<>();
		for(Product p : prod) {
			int yr = p.getWarranty();
			if(yr>=n) {
				prods.add(p);
			}
		}
		return prods;
	}
	*/
	
	
}
