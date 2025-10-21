package com.exp.oauth2.controller;

import com.exp.oauth2.entity.Book;
import com.exp.oauth2.entity.User;
import com.exp.oauth2.service.BookService;
import com.exp.oauth2.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final UserService userService;

    @GetMapping
    public String listBooks(@AuthenticationPrincipal Object principal, Model model) {
        User user = getCurrentUser(principal);
        List<Book> books = bookService.getAllBooksForUser(user);
        model.addAttribute("books", books);
        return "books/list";
    }

    @GetMapping("/new")
    public String newBookForm(Model model) {
        model.addAttribute("book", new Book());
        return "books/form";
    }

    @PostMapping
    public String saveBook(@AuthenticationPrincipal Object principal,
                          @ModelAttribute Book book) {
        User user = getCurrentUser(principal);
        bookService.saveBook(book, user);
        return "redirect:/books";
    }

    @GetMapping("/edit/{id}")
    public String editBookForm(@AuthenticationPrincipal Object principal,
                              @PathVariable Long id, Model model) {
        User user = getCurrentUser(principal);
        Optional<Book> book = bookService.getBookByIdAndUser(id, user);
        if (book.isPresent()) {
            model.addAttribute("book", book.get());
            return "books/form";
        }
        return "redirect:/books";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@AuthenticationPrincipal Object principal,
                           @PathVariable Long id) {
        User user = getCurrentUser(principal);
        bookService.deleteBook(id, user);
        return "redirect:/books";
    }

    // REST API endpoints
    @GetMapping("/api")
    @ResponseBody
    public List<Book> getUserBooksApi(@AuthenticationPrincipal Object principal) {
        User user = getCurrentUser(principal);
        return bookService.getAllBooksForUser(user);
    }

    @PostMapping("/api")
    @ResponseBody
    public ResponseEntity<Book> createBookApi(@AuthenticationPrincipal Object principal,
                                             @RequestBody Book book) {
        User user = getCurrentUser(principal);
        Book savedBook = bookService.saveBook(book, user);
        return ResponseEntity.ok(savedBook);
    }

    @PutMapping("/api/{id}")
    @ResponseBody
    public ResponseEntity<Book> updateBookApi(@AuthenticationPrincipal Object principal,
                                             @PathVariable Long id,
                                             @RequestBody Book book) {
        User user = getCurrentUser(principal);
        book.setId(id);
        Book updatedBook = bookService.updateBook(book, user);
        return ResponseEntity.ok(updatedBook);
    }

    @DeleteMapping("/api/{id}")
    @ResponseBody
    public ResponseEntity<Void> deleteBookApi(@AuthenticationPrincipal Object principal,
                                             @PathVariable Long id) {
        User user = getCurrentUser(principal);
        bookService.deleteBook(id, user);
        return ResponseEntity.ok().build();
    }

    private User getCurrentUser(Object principal) {
        String email = "";

        if (principal instanceof OAuth2User oAuth2User) {
            email = oAuth2User.getAttribute("email");
        } else if (principal instanceof UserDetails userDetails) {
            if (userDetails instanceof User user) {
                email = user.getEmail();
            } else {
                email = userDetails.getUsername();
            }
        }

        return userService.findByEmail(email).orElseThrow();
    }
}