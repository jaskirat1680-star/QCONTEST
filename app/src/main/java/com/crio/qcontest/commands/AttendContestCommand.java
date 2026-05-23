package com.crio.qcontest.commands;

import java.util.List;

import com.crio.qcontest.entities.Contestant;
import com.crio.qcontest.services.ContestService;

public class AttendContestCommand implements ICommand {

    private final ContestService contestService;

    public AttendContestCommand(ContestService contestService) {
        this.contestService = contestService;
    }

    @Override
    public void invoke(List<String> tokens) {
          if (tokens.size() != 3) {
            throw new IllegalArgumentException("Usage: ATTEND_CONTEST,<contestId>,<userId>");
        }
    
        Long contestId = Long.valueOf(tokens.get(1));
        Long userId = Long.valueOf(tokens.get(2));
    
        Contestant contestant = contestService.attendContest(contestId, userId);
    
        if (contestant == null) {
            System.out.println("Unable to attend contest: check if userId or contest ID is valid.");
        } else {
            System.out.println(contestant);
        }
    } 
}