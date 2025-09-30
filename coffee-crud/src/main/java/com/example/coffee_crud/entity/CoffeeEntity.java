package com.example.coffee_crud.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;


@Entity
@Getter
@Setter
@ToString
public class CoffeeEntity {

		@Id
		@GeneratedValue(strategy =GenerationType.IDENTITY)
		private Long id;
		private String name;
		private String description;
		private String imageUrl;
		private Double ratings;
		private String menu;
		private String addons;
		private String pastries;

	}
