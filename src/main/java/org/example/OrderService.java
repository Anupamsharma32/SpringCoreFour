package org.example;

public class OrderService {
    EmailService emailService=new EmailService();
    public void placeOrder(){
        System.out.println("order placed");
        emailService.sendNotification();
    }
}
