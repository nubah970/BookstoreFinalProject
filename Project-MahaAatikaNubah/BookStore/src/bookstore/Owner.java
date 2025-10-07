/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bookstore;

/**
 *
 * @author n9choudh
 */
import java.util.ArrayList;

public class Owner extends User {
    private static final String DEFAULT_USERNAME = "admin";
    private static final String DEFAULT_PASSWORD = "admin";

    public Owner() {
        super(DEFAULT_USERNAME, DEFAULT_PASSWORD);
    }

    // Add a new customer to the bookstore
    public void addCustomer(Bookstore bookstore, Customer customer) {
        bookstore.getUserList().add(customer);
        System.out.println("Customer added: " + customer.getUsername());
    }

    // Remove a customer from the bookstore
    public void deleteCustomer(Bookstore bookstore, String username) {
        bookstore.getUserList().removeIf(user -> user.getUsername().equals(username) && user instanceof Customer);
        System.out.println("Customer removed: " + username);
    }

    // Add a new book to the bookstore
    public void addBook(Bookstore bookstore, Book book) {
        bookstore.addBook(book);
    }

    // Remove a book from the bookstore
    public void deleteBook(Bookstore bookstore, String bookName) {
        bookstore.deleteBook(bookName);
    }
}

