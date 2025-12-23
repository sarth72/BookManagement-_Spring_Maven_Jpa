package com.example.SpringHibernate_Jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.SpringHibernate_Jpa.Entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book,Long> {
	

}
