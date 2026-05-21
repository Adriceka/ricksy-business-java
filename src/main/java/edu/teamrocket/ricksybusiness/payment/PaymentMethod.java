package edu.teamrocket.ricksybusiness.payment;

public interface PaymentMethod {
    String number();
    String cardOwner();
    double credit();
    boolean pay(double amount);
}