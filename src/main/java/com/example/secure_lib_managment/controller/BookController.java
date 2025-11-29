package com.example.secure_lib_managment.controller;

import com.example.secure_lib_managment.entity.Book;
import com.example.secure_lib_managment.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor

public class BookController {
        private final BookService service;

        @PostMapping
        public ResponseEntity<Book> createBook(@RequestBody Book book) {
            Book created = service.create(book);
            return ResponseEntity.created(URI.create("/api/books/" + created.getId())).body(created);
        }

        @GetMapping
        public ResponseEntity<List<Book>> getAllBooks() {
            return ResponseEntity.ok(service.findAll());
        }

        @GetMapping("/{id}")
        public ResponseEntity<Book> getById(@PathVariable Long id) {
            return service.findById(id)
                    .map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.notFound().build());
        }

        @PutMapping("/{id}")
        public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book book) {
            return service.update(id, book)
                    .map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.notFound().build());
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
            boolean removed = service.delete(id);
            return removed ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
        }

}
