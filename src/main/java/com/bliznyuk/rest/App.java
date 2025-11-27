package com.bliznyuk.rest;

import com.bliznyuk.rest.config.AppConfig;
import com.bliznyuk.rest.model.User;
import com.bliznyuk.rest.util.ConnectionToServer;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        ConnectionToServer connectionToServer = context.getBean(ConnectionToServer.class);
        User user = new User(3L, "James", "Brown", (byte)99);

        System.out.println(connectionToServer.getAllUsers());

        connectionToServer.saveUser(user);
        user.setName("Thomas");
        user.setLastName("Shelby");
        connectionToServer.updateUser(user);
        connectionToServer.deleteUser(user);
    }
}
