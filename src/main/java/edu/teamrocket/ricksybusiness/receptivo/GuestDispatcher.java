package edu.teamrocket.ricksybusiness.receptivo;
import edu.teamrocket.ricksybusiness.payment.PaymentMethod;

public interface GuestDispatcher {

    void dispatch(PaymentMethod card);

}