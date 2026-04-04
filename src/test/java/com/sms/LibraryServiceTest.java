package com.library;

import com.library.model.Book;
import com.library.service.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LibraryServiceTest {

    LibraryService service = new LibraryServiceImpl();

    @Test
    void testAddBook() {
        service.addBook(new Book(1, "Java"));
        assertEquals(1, service.getAllBooks().size());
    }

    @Test
    void testIssueBook() {
        service.addBook(new Book(2, "Python"));
        service.issueBook(2);
        assertTrue(service.getAllBooks().get(0).isIssued());
    }
}