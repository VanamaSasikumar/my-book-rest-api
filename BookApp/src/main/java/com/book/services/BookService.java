package com.book.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.book.entity.Book;
import com.book.repo.BookRepo;

@Component
public class BookService {
	
	@Autowired
	BookRepo br;

	public List<Book> getAllBooks() {
	
	return	(List<Book>) br.findAll();
		
	}

	public Book getBook(int bid) {
		// TODO Auto-generated method stub
		return br.findById(bid);
	}

	public String insertBook(Book b) {
		
		br.save(b);
		
		return "success";
		
	}

	public String deleteBook(int bid) {
	
		Book b= br.findById(bid);
		
		br.delete(b);
		
		//br.delete(br.findById(bid));
		
		return "Book Deleted";
		
		
	}

	public String updateBook(int bid, Book b) {
		
	if(br.findById(bid)!=null) {
		br.save(b);
		
		return "updated";
	}
	else
	{
		return "failure";
	}
		
	}

}
