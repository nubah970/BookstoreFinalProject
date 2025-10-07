/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bookstore;

/**
 *
 * @author n9choudh
 */
public class Gold extends CustomerStatus {
    @Override
    public void redeemPoints(Customer customer, int amount) {
        if (customer.getPoints() >= amount) {
            customer.setPoints(customer.getPoints() - amount);
            System.out.println("Redeemed " + amount + " points. Remaining: " + customer.getPoints());
        } else {
            System.out.println("Not enough points to redeem.");
        }
    }

    @Override
    public void updatePoints(Customer customer, int bookPrice) {
        int newPoints = customer.getPoints() + (bookPrice / 5); // 20% of book price
        customer.setPoints(newPoints);
        System.out.println("Earned " + (bookPrice / 5) + " points (Gold Bonus!). Total: " + customer.getPoints());
    }
}
