package com.example.crud.model.Controller;

import com.example.crud.model.Model.BookModel;
import com.example.crud.model.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RequestMapping(path = "/books")
@RestController
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public List<BookModel> listBook() {
        return bookService.listBook();
    }


    @PostMapping
    public BookModel criarLivro(@RequestBody BookModel bookModel) {
        return bookService.criarLivro(bookModel);

    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        bookService.deletar(id);
    }







}