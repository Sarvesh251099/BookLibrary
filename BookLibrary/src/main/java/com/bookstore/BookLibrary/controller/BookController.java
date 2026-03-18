package com.bookstore.BookLibrary.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import com.bookstore.BookLibrary.entity.Book;
import com.bookstore.BookLibrary.entity.MyBookList;
import com.bookstore.BookLibrary.service.BookService;
import com.bookstore.BookLibrary.service.MyBookListService;

@RestController
// /api will be used before every url.It will clearly say that it is Restapi
@RequestMapping("/api")
public class BookController {

	@Autowired
	private BookService service;
	
	@Autowired
	private MyBookListService myBookListService;
	
	@GetMapping("/books")
	public ResponseEntity<String> home() {
		return ResponseEntity.ok("Book Store backend is running");
	}
	
//	@GetMapping("/book_register")
//	public ResponseEntity<String> bookRegister() {
//		return 	
//	}
	
	@GetMapping("/available_books")
	public ModelAndView getAllBooks() {
		List<Book> list = service.getAllBook();
		
		return new ModelAndView("bookList","book",list);
	}
	
	@GetMapping("/save")
	public String addBook(@ModelAttribute Book b) {
		service.save(b);
		return "redirect:/available_books";		
	}
	
	@GetMapping("/my_books")
	public String getMyBooks(Model model) {
		
		List<MyBookList> list = myBookListService.getAllMyBooks();
		model.addAttribute("book", list);
		return "myBooks";
	}
}
