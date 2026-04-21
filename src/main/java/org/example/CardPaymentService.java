package org.example;

public class CardPaymentService implements PaymentService{
    @Override
    public void pay() {
        System.out.println("Оплата карткою: ");
    }
}
