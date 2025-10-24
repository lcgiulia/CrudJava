package com.example.crud.model.Repository;

import com.example.crud.model.Model.BookModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<BookModel, Long> {

}
