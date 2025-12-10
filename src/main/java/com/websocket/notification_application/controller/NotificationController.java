package com.websocket.notification_application.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class NotificationController {


    // This is the portion of SERVER APPLICATION

    @MessageMapping("/sendMessage") // for client the url like /app/sendMessage
    @SendTo("/topic/notifications")  //
    public String sendMessage(String message){
        System.out.println("Sending notification message: " + message);
        return message;
    }
}
