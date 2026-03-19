package com.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.Category;
import com.entity.Product;
import com.repository.categoryRepository;
import com.repository.productRepository;

@Service
public class categoryService {
	@Autowired
	productRepository prepo;
	
	@Autowired
	categoryRepository crepo;
	
	//ADD NEW CATEGORY AND PRODUCT
	public String addCategory(Category c) {
		for(Product p:c.getProducts()) {
			p.setCategory(c);
		}
		crepo.save(c);
		return "Category and Trainer Added Succesfully.";
	}
	
	//FIND ALL CATEGORY AND ITS PRODUCT
	public List<Category> getAllCategory(){
		return crepo.findAll();
	}
	
	//DELETE CATEGORY BY ID
	public String deleteByCid(int cid) {
		Category existing=crepo.findById(cid).orElse(null);
		if(existing==null) {
			return "No Matching Category Found.";
		}
		else {
			crepo.deleteById(cid);
			return "Category is Deleted Succesfully.";
		}
	}
	
	//	DELETE PRODUCT BY ID
	public String deleteByPid(int pid) {
		Product existing=prepo.findById(pid).orElse(null);
		if(existing==null) {
			return "No matching record found for deletion.";
		}
		else {
			prepo.deleteById(pid);
			return "Product is Deleted Succesfully.";
		}
	}
	
	//UPDATE CATEGORY AND PRODUCTS BY ITS ID'S
	public String updateByCid(int cid,Category newdata) {
		Category existing=crepo.findById(cid).orElse(null);
		if(existing==null) {
			return "No matching category found for updation.";
		}
		
		if(newdata.getCname()==null 
				&& newdata.getProducts()==null
				&& newdata.getProducts().isEmpty()) {
			return "No new Data is provided for updation.";
		}
		
		if(newdata.getCname()!=null) {
			existing.setCname(newdata.getCname());
		}
		
		if(newdata.getProducts()!=null && !newdata.getProducts().isEmpty()) {
			for(Product p:newdata.getProducts()) {
				if(p.getPid()!=0) {
					Product existprod=prepo.findById(p.getPid()).orElse(null);
					if(existprod==null) {
						return "No Matching Product for this id.";
					}
					else {
						existprod.setPname(p.getPname());
					}
				}
				else {
					p.setCategory(existing);
					existing.getProducts().add(p);
				}
			}
		}
		crepo.save(existing);
		return "Category and Product updated succesfully.";
	}
}
