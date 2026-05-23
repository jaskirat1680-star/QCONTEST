package com.crio.qcontest.commands;

import java.util.List;

import com.crio.qcontest.entities.User;
import com.crio.qcontest.services.UserService;

public class CreateUserCommand implements ICommand{

    private final UserService userService;

    public CreateUserCommand(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void invoke(List<String> tokens) {
        if (tokens.size() != 2) {
            throw new IllegalArgumentException("Usage: CREATE_USER,<username>");
        }
        String username = tokens.get(1);
        User user = userService.createUser(username);
        System.out.println("User Id: " + user.getId());
    }
    
}