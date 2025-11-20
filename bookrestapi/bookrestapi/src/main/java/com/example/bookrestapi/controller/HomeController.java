package com.example.bookrestapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.bookrestapi.model.*;
import com.example.bookrestapi.service.*;
@RestController
public class HomeController {

	@Autowired
	BookService bs;
	@GetMapping("/books")
	public List<Book> set1()
	{
		return bs.get2();
	}
	
	@PostMapping("/books")
	public Book set2(@RequestBody Book b)
	{
		return bs.get1(b);
	}
	
	@GetMapping("/books/{id}")
	public Book set3(@PathVariable Long id)
	{
		return bs.get3(id);
	}
	
	@DeleteMapping("/books/{id}")
	public String set4(@PathVariable Long id)
	{
		bs.get4(id);
		return "delete successfully";
	}
	
	@PutMapping("/books/{id}")
	public Book set5(@PathVariable Long id,Book b)
	{
		return bs.get5(id, b);
	}
}
