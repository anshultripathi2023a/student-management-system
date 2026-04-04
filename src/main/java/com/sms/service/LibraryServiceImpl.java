package com.library.service;

import com.library.model.Book;
import java.util.*;

public class LibraryServiceImpl implements LibraryService {

    private Map<Integer, Book> bookMap = new HashMap<>();

    @Override
    public void addBook(Book book) {
        bookMap.put(book.getId(), book);
    }

    @Override
    public List<Book> getAllBooks() {
        return new ArrayList<>(bookMap.values());
    }

    @Override
    public void issueBook(int id) {
        Book b = bookMap.get(id);
        if (b != null) b.issueBook();
    }

    @Override
    public void returnBook(int id) {
        Book b = bookMap.get(id);
        if (b != null) b.returnBook();
    }

    @Override
    public void deleteBook(int id) {
        bookMap.remove(id);
    }
}