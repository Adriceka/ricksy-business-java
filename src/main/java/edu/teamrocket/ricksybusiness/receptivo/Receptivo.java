package edu.teamrocket.ricksybusiness.receptivo;

import edu.teamrocket.ricksybusiness.payment.CreditCard;
import java.util.ArrayList;
import java.util.List;

public class Receptivo {
    
    private final List<GuestDispatcher> observers = new ArrayList<>();

    public Receptivo() {}

    public void registra(GuestDispatcher observer) {
        this.observers.add(observer);
    }

    public void dispatch(CreditCard card) {
        for (GuestDispatcher observer : this.observers) {
            observer.dispatch(card);
        }
    }
}