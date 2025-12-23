package com.example.SpringHibernate_Jpa.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SpringHibernate_Jpa.Entity.Book;
import com.example.SpringHibernate_Jpa.repository.BookRepository;

@Service
public class BookServices {
	
	
	
	
	
	
	@Autowired
	BookRepository bookrepo;
	
	

	public void save(Book b) {
		bookrepo.save(b);
	}



	public List<Book> getall() {
		// TODO Auto-generated method stub
		return bookrepo.findAll();
	}
	
	
	

}
