package com.example.secure_lib_managment.service;

import com.example.secure_lib_managment.entity.Book;
import com.example.secure_lib_managment.repository.BookRepository;
import com.example.secure_lib_managment.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository repo;
    private final UserRepository userRepository;


    public Book create(Book book) {
        Long uid = getUid();

        book.setUserId(uid);

        return repo.save(book);
    }

    public List<Book> findAll() {
        return repo.findAll();
    }

    public Optional<Book> findById(Long id) {
        return repo.findById(id);
    }

    public Optional<Book> update(Long id, Book updated) {

        Long uid = getUid();

        return repo.findById(id).map(existing -> {
            existing.setTitle(updated.getTitle());
            existing.setAuthor(updated.getAuthor());
            existing.setAvailableCopies(updated.getAvailableCopies());
            existing.setUserId(uid);
            return repo.save(existing);
        });
    }

    public boolean delete(Long id) {
        return repo.findById(id).map(b -> {
            repo.delete(b);
            return true;
        }).orElse(false);
    }

    private Long getUid() {
        SecurityContext securityContext = SecurityContextHolder.getContext();
        String userName = securityContext.getAuthentication().getName();

        Long uid = userRepository.findByUsername(userName)
                .map(user -> user.getId())
                .orElseThrow(()-> new UsernameNotFoundException("User not found"));
        return uid;
    }
}
