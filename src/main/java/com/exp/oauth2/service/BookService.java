package com.exp.oauth2.service;

import com.exp.oauth2.entity.Book;
import com.exp.oauth2.entity.User;
import com.exp.oauth2.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    public List<Book> getAllBooksForUser(User user) {
        return bookRepository.findByUser(user);
    }

    public List<Book> searchBooksForUser(User user, String searchTerm) {
        return bookRepository.findByUserAndTitleContainingIgnoreCase(user, searchTerm);
    }

    public Optional<Book> getBookByIdAndUser(Long bookId, User user) {
        return bookRepository.findById(bookId)
                .filter(book -> book.getUser().getId().equals(user.getId()));
    }

    public Book saveBook(Book book, User user) {
        book.setUser(user);
        return bookRepository.save(book);
    }

    public Book updateBook(Book book, User user) {
        // Ensure the book belongs to the user
        if (!book.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You can only update your own books");
        }
        return bookRepository.save(book);
    }

    public void deleteBook(Long bookId, User user) {
        Optional<Book> book = bookRepository.findById(bookId);
        if (book.isPresent() && book.get().getUser().getId().equals(user.getId())) {
            bookRepository.deleteById(bookId);
        } else {
            throw new RuntimeException("Book not found or you don't have permission to delete it");
        }
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
}