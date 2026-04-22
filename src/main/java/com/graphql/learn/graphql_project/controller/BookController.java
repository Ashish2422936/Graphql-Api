package com.graphql.learn.graphql_project.controller;

import com.graphql.learn.graphql_project.entities.Book;
import com.graphql.learn.graphql_project.services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class BookController {

    @Autowired
    private BookService bookService;



    public Book createBook(@RequestBody Book book)
    {
        return this.bookService.create(book);
    }

    //getAll
    @QueryMapping("getAllBooks")
    public List<Book> getAllBooks(){
        return this.bookService.getAllBooks();
    }

    @QueryMapping("getBook")
    public Book getBook(@Argument int bookId){
        return this.bookService.get(bookId);
    }


}
