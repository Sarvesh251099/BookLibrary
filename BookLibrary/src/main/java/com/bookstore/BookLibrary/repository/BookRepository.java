package com.bookstore.BookLibrary.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bookstore.BookLibrary.entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {

	
}
