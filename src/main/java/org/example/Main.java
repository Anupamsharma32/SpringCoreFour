package org.example;

import org.example.Notificaton.EmailService;
import org.example.Notificaton.NotificationService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        NotificationService notificationService=new EmailService();
        OrderService orderService=new OrderService(notificationService);
        orderService.placeOrder();

    }
}