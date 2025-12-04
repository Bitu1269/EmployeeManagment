package com.employee;

import java.util.*;

public class UserService {

    private List<User> users = new ArrayList<>();

    public UserService(){
        users.add(new User("admin", "admin123", "admin"));
        users.add(new User("john", "1234", "employee"));
    }

    public User login(String username, String password){
        for(User user : users){
            if(user.getUsername().equals(username) && user.getPassword().equals(password)){
                return user;
            }
        }
        return null;
    }
}
