package com.library;

import com.library.model.Book;
import com.library.service.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        LibraryService service = new LibraryServiceImpl();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add 2.View 3.Issue 4.Return 5.Delete 6.Exit");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    service.addBook(new Book(id, title));
                    break;

                case 2:
                    service.getAllBooks().forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("Book ID: ");
                    service.issueBook(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Book ID: ");
                    service.returnBook(sc.nextInt());
                    break;

                case 5:
                    System.out.print("Book ID: ");
                    service.deleteBook(sc.nextInt());
                    break;

                case 6:
                    System.exit(0);
            }
        }
    }
}