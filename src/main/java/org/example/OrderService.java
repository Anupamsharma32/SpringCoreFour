package org.example;

import org.example.Notificaton.EmailService;
import org.example.Notificaton.NotificationService;
import org.example.Notificaton.SmsService;

public class OrderService {
//    EmailService emailService=new EmailService();
    NotificationService notificationService;
    public OrderService(NotificationService notificationService){
        this.notificationService=notificationService;
    }

    public void setNotificationService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public OrderService(){

    }
    public void placeOrder(){
        System.out.println("order placed");
        notificationService.sendNotification();
    }
}
