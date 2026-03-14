package com.example.library.controller;

import com.example.library.model.Book;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class LibraryController {

    private List<Book> books = new ArrayList<>();

    public LibraryController() {
        // Adding some sample books initially
        books.add(new Book(1, "The Great Gatsby", "F. Scott Fitzgerald", 10.99));
        books.add(new Book(2, "1984", "George Orwell", 12.99));
        books.add(new Book(3, "To Kill a Mockingbird", "Harper Lee", 8.99));
    }

    // Task 2: /welcome returning a welcome message
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Online Library System!";
    }

    // Task 3: /count returning integer representing total books
    @GetMapping("/count")
    public int getBookCount() {
        return books.size();
    }

    // Task 4: /price returning a sample book price as double
    @GetMapping("/price")
    public double getSamplePrice() {
        if (!books.isEmpty()) {
            return books.get(0).getPrice();
        }
        return 0.0;
    }

    // Task 5: /books returning list of book titles
    @GetMapping("/books")
    public List<String> getBookTitles() {
        return books.stream()
                .map(Book::getTitle)
                .collect(Collectors.toList());
    }

    // Task 6: /books/{id} returning book details using @PathVariable
    @GetMapping("/books/{id}")
    public Book getBookById(@PathVariable int id) {
        return books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // Task 7: /search?title=... accepts a request parameter and returns a confirmation message
    @GetMapping("/search")
    public String searchBookByTitle(@RequestParam("title") String title) {
        boolean found = books.stream()
                .anyMatch(book -> book.getTitle().equalsIgnoreCase(title));
        
        if (found) {
            return "Confirmation: Book with title '" + title + "' exists in our library.";
        } else {
            return "Confirmation: Book with title '" + title + "' was not found.";
        }
    }

    // Task 8: /author/{name} returning formatted message with author's name
    @GetMapping("/author/{name}")
    public String getAuthorDetails(@PathVariable String name) {
        return "You are viewing details about the author: " + name;
    }

    // Task 9: /addbook using @PostMapping accepting a Book object and adding to in-memory list
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        books.add(book);
        return "Book added successfully! Total books: " + books.size();
    }

    // Task 10: /viewbooks using @GetMapping returning all added Books
    @GetMapping("/viewbooks")
    public List<Book> viewAllBooks() {
        return books;
    }
}
