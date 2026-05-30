package com.springboot.tutorial.module1Introduction.impl;

import com.springboot.tutorial.module1Introduction.NotificationService;

public class SmsNotificationService implements NotificationService {

    @Override
    public void send(String message) {
        System.out.println("Sms sending..."+ message);
    }
}
