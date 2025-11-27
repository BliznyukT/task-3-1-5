package com.bliznyuk.rest.util;

import com.bliznyuk.rest.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class ConnectionToServer {
    private final String URL = "http://94.198.50.185:7081/api/users";
    private final RestTemplate restTemplate;
    private String myJsessionId;
    private String answer;
    private final HttpHeaders HEADERS = new HttpHeaders();

    @Autowired
    public ConnectionToServer(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<User> getAllUsers() {
        ResponseEntity<List<User>> response = restTemplate.exchange(URL,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<User>>() {
                });
        List<String> cookies = response.getHeaders().get("Set-Cookie");

        if (cookies != null) {
            for (String cookie : cookies) {
                if (cookie.startsWith("JSESSIONID=")) {
                    myJsessionId = cookie.split(";")[0];
                }
            }
            System.out.println(myJsessionId);
            HEADERS.add(HttpHeaders.COOKIE, myJsessionId);
        }
        return response.getBody();
    }

    public void saveUser(User user) {
        HttpEntity<User> request = new HttpEntity<>(user, HEADERS);
        ResponseEntity<String> responseEntity = restTemplate.exchange(URL,
                HttpMethod.POST,
                request,
                String.class);
        System.out.println("User has been added to db");
        System.out.println(responseEntity.getBody());
        answer = responseEntity.getBody();
    }

    public void updateUser(User updUser) {
        HttpEntity<User> request = new HttpEntity<>(updUser, HEADERS);
        ResponseEntity<String> putResponse = restTemplate.exchange(URL,
                HttpMethod.PUT,
                request,
                String.class);
        System.out.println("User with id " + updUser.getId() + " has been updated");
        System.out.println();
        answer += putResponse.getBody();
        System.out.println(answer);
    }

    public void deleteUser(User user) {
        HttpEntity<User> request = new HttpEntity<>(user, HEADERS);

        ResponseEntity<String> deleteResponse = restTemplate.exchange(URL + "/" + user.getId(),
                HttpMethod.DELETE,
                request,
                String.class);
        answer += deleteResponse.getBody();
        System.out.println(answer);
    }
}