/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bookstore;

import java.util.ArrayList;

/**
 *
 * @author n9choudh
 */
public class Customer extends User {
    private int points;
    private CustomerStatus status;

    public Customer(String username, String password) {
        super(username, password);
        this.points = 0;
        this.status = new Silver(); // Default status
    }

    // Buy a book and update points
    private ArrayList<Book> purchasedBooks = new ArrayList<>();

    public void buyBook(Book book) {
        purchasedBooks.add(book);  // Add to purchased books
        status.updatePoints(this, (int) book.getPrice());
    }

    public ArrayList<Book> getPurchasedBooks() {
        return purchasedBooks;
    }

    // Redeem points
    public void redeemPoints(int amount) {
        status.redeemPoints(this, amount);
    }

    // Getters and Setters
    
    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
        updateStatus();
    }

    public CustomerStatus getStatus() {
        return status;
    }

    public void setStatus(CustomerStatus status) {
        this.status = status;
    }

    // Update status based on points
    private void updateStatus() {
        if (points >= 1000) {
            status = new Gold();
        } else {
            status = new Silver();
        }
    }

    
}
