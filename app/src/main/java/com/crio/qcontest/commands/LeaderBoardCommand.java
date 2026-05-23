package com.crio.qcontest.commands;

import java.util.List;

import com.crio.qcontest.entities.User;
import com.crio.qcontest.services.UserService;

public class LeaderBoardCommand implements ICommand {

    private final UserService userService;

    public LeaderBoardCommand(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void invoke(List<String> tokens) {
        if (tokens.size() != 2) {
            throw new IllegalArgumentException("Usage: LEADERBOARD,<order>");
        }
        String order = tokens.get(1);
        List<User> leaderboard = userService.showLeaderBoard(order);
    
        if (leaderboard == null || leaderboard.isEmpty()) {
            System.out.println("No users found in leaderboard.");
            return;
        }
    
        for (User user : leaderboard) {
            System.out.println(user.getUsername() + " : " + user.getScore());
        }
    }
}