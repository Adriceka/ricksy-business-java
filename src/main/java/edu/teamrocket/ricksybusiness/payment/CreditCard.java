package edu.teamrocket.ricksybusiness.payment;

public class CreditCard implements PaymentMethod {
    private final String cardOwner;
    private final String number;
    private double credit = 3000.0;
    private final String SYMBOL = "EZI";

    public CreditCard(String cardOwner, String number) {
        this.cardOwner = cardOwner;
        this.number = number;
    }

    @Override
    public boolean pay(double charge) {
        if (charge > this.credit) {
            return false;
        } else {
            this.credit -= charge;
            return true;
        }
    }

    @Override
    public String number() {
        return this.number;
    }

    @Override
    public String cardOwner() {
        return this.cardOwner;
    }

    @Override
    public double credit() {
        return this.credit;
    }

    @Override
    public String toString() {
        return "owner: " + cardOwner + "\n" +
               "number: " + number + "\n" +
               "credit: " + credit + SYMBOL;
    }
}