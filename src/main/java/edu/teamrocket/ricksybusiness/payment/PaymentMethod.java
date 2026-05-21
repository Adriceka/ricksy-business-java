package edu.teamrocket.ricksybusiness.payment;

public interface PaymentMethod {
    boolean pay(double charge);
    String number();
    String cardOwner();
    String type();
    Double credit(); 
}