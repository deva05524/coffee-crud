package com.example.coffee_crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.coffee_crud.entity.CoffeeEntity;





public interface CoffeeRepository extends JpaRepository <CoffeeEntity,Long>{

	
}
