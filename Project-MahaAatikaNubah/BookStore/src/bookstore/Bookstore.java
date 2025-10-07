/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bookstore;

/**
 *
 * @author n9choudh
 */
import java.io.*;
import java.util.ArrayList;

public class Bookstore {
    private ArrayList<Book> bookList;
    private ArrayList<User> userList;

    public Bookstore() {
        bookList = new ArrayList<>();
        userList = new ArrayList<>();
    }

    // Add a book to the bookstore
    public void addBook(Book book) {
        bookList.add(book);
        System.out.println("Book added: " + book.getName());
    }

    // Remove a book from the bookstore
    public void deleteBook(String bookName) {
        bookList.removeIf(book -> book.getName().equalsIgnoreCase(bookName));
        System.out.println("Book removed: " + bookName);
    }

    // Read book details from a file
    public void read(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] details = line.split(",");
                if (details.length == 2) {
                    String name = details[0];
                    double price = Double.parseDouble(details[1]);
                    bookList.add(new Book(name, price));
                }
            }
            System.out.println("Books loaded from file.");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // Write book details to a file
    public void write(String filename) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (Book book : bookList) {
                bw.write(book.getName() + "," + book.getPrice());
                bw.newLine();
            }
            System.out.println("Books saved to file.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    // Getter methods
    public ArrayList<Book> getBookList() {
        return bookList;
    }

    public ArrayList<User> getUserList() {
        return userList;
    }
}
