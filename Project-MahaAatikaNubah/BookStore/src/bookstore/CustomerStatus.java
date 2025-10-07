/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bookstore;

/**
 *
 * @author n9choudh
 */
public abstract class CustomerStatus {
    public abstract void redeemPoints(Customer customer, int amount);
    public abstract void updatePoints(Customer customer, int bookPrice);
}


