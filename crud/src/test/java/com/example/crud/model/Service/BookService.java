package com.example.crud.model.Service;

import com.example.crud.model.Model.BookModel;
import com.example.crud.model.Repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.awt.print.Book;
import java.util.List;

@Service
public class BookService {

    @Autowired
    public BookRepository bookService;

    public List<BookModel> listBook() {
        return bookService.findAll();
    }

    public BookModel criarLivro(BookModel bookModel){
        return bookService.save(bookModel);

    }

    public void deletar(Long id){
        bookService.deleteById(id);
    }

    public void atualizarLivro(Long id, BookModel bookModel){


    }

}