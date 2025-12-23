package com.example.SpringHibernate_Jpa.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.SpringHibernate_Jpa.Entity.Book;
import com.example.SpringHibernate_Jpa.services.BookServices;

@Controller
public class HomeController {
	
	
	@Autowired
	BookServices bookservices;
	
	
	
	
	@GetMapping("/")
	private String gh() {
		return"index";

	}
	
	@PostMapping("/submit")
	private String home( @ModelAttribute Book b) {
		
		bookservices.save(b);
		
		return "success" ;
		

	}
	
	
	
	@PostMapping("/v")
	private String veiwall(Model model) {
		
		model.addAttribute("id",bookservices.getall());
	
		
		
		return "ViewAll";
		

	}
	

}
