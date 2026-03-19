package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.entity.Category;
import com.service.categoryService;

@RestController
public class categoryController {
	@Autowired
	categoryService service;
	
	@PostMapping("/addcategory")
	public String addcategory(@RequestBody Category c) {
		return service.addCategory(c);
	}
	
	@GetMapping("/allcategory")
	public List<Category> allcategory(){
		return service.getAllCategory();
	}
	
	@DeleteMapping("/deletebycid")
	public String deletebyid(@RequestParam int cid) {
		return service.deleteByCid(cid);
	}
	
	@PutMapping("/updatebyid")
	public String updatebyid(@RequestParam int cid,@RequestBody Category c) {
		return service.updateByCid(cid, c);
	}
	
	@DeleteMapping("deletebypid")
	public String deletebypid(@RequestParam int pid) {
		return service.deleteByPid(pid);
	}
}
