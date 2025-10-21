package com.exp.oauth2.repository;

import com.exp.oauth2.entity.Book;
import com.exp.oauth2.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByUser(User user);
    List<Book> findByUserId(Long userId);
    List<Book> findByTitleContainingIgnoreCase(String title);
    List<Book> findByAuthorContainingIgnoreCase(String author);
    List<Book> findByUserAndTitleContainingIgnoreCase(User user, String title);
}