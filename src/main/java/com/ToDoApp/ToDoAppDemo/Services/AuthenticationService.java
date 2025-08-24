package com.ToDoApp.ToDoAppDemo.Services;

import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {
    private String username="jojo";
    private String password="gardal";
    public boolean authenticate(String username, String password){
        return (this.username.equalsIgnoreCase(username)&&this.password.equalsIgnoreCase(password));
    }
}
