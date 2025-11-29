package com.example.secure_lib_managment.repository;

import com.example.secure_lib_managment.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
