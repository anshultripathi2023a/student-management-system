package com.library.service;

import com.library.model.Book;
import java.util.List;

public interface LibraryService {
    void addBook(Book book);
    List<Book> getAllBooks();
    void issueBook(int id);
    void returnBook(int id);
    void deleteBook(int id);
}