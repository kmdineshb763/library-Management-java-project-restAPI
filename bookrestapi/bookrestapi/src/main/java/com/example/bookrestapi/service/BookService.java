package com.example.bookrestapi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.*;
import com.example.bookrestapi.model.*;
import com.example.bookrestapi.dao.*;

@Service
public class BookService {

	@Autowired
	BookRepo r;
	//save
	public Book get1(Book b)
	{
		return r.save(b);
	}
	//select all
	public List<Book> get2()
	{
		return r.findAll();
	}

	//particular select
    public Book get3(Long id) {
        return r.findById(id).orElse(null);
    }
	//delete
    public void get4(Long id)
    {
    	   r.deleteById(id);
    }
    //update
    public Book get5(Long id, Book b) {
        return r.findById(id)
                .map(book -> {
                    book.setTitle(b.getTitle());
                    book.setAuthor(b.getAuthor());
                    book.setPrice(b.getPrice());
                    return r.save(b);
                }).orElse(null);
    }


}

