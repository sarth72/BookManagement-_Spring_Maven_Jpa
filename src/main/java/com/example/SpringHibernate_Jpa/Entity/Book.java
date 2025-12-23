package com.example.SpringHibernate_Jpa.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity

@Table (name = "Book345")
public class Book {
	
	
	@Id
	
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;
	String name;
	String author;
	String genre;
	double price;
	
	
	
	
	
	public Book() {
		
	}
	
	
	public Book(String name, String author, String genre, double price) {
		this.name = name;
		this.author = author;
		this.genre = genre;
		this.price = price;
	}
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public String getGenre() {
		return genre;
	}
	public void setGenre(String genre) {
		this.genre = genre;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	
	
	
	
	
	
	

}
