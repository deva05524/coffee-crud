package com.example.coffee_crud.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.coffee_crud.entity.CoffeeEntity;
import com.example.coffee_crud.repository.CoffeeRepository;


@Controller
public class CoffeeController {
	@Autowired
	CoffeeRepository repository;
	
	
	@GetMapping("/")
	public String loadMain() {
		return "main.html";
	}
	
	@GetMapping("/add-coffee")
	public String loadAddcoffee() {
		return "add.html";
	}
    
	@PostMapping("/add-coffee")
	public String addCoffee(@ModelAttribute CoffeeEntity coffee,ModelMap map){
		repository.save(coffee);
		map.put("message", "Record added successfully");
		return "main.html";
	}

	@GetMapping("/view-coffee")
	public String viewCoffee(ModelMap map) {
		List<CoffeeEntity> coffee = repository.findAll();
		map.put("coffee", coffee);
		return "coffee.html";
	}
	
	@GetMapping("/delete")
	public String deleteCoffee(@RequestParam Long id, ModelMap map) {
		repository.deleteById(id);
		map.put("message","Data Deleted Success");
		return viewCoffee(map);	
}
	
	@GetMapping("/edit")
	public String editCoffee(@RequestParam Long id, ModelMap map) {
	 CoffeeEntity coffee =repository.findById(id).orElseThrow();
		map.put("coffee",coffee);
		return "edit.html";
	
}
	
	@PostMapping("/update-coffee")
	public String updateCoffee(@ModelAttribute CoffeeEntity coffee, ModelMap map) {
	 repository.save(coffee);
		map.put("message","Record Updated Success");
		return viewCoffee(map);
	}
}
