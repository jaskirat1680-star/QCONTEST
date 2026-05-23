package com.crio.qcontest.commands;

import java.util.List;

import com.crio.qcontest.entities.Contest;
import com.crio.qcontest.entities.DifficultyLevel;
import com.crio.qcontest.services.ContestService;

public class ListContestsCommand implements ICommand {

    private final ContestService contestService;

    public ListContestsCommand(ContestService contestService) {
        this.contestService = contestService;
    }

    @Override
    public void invoke(List<String> tokens) {
        List<Contest> contests;
        if (tokens.size() == 1) {
            contests = contestService.listContests(null);
        } else if (tokens.size() == 2) {
            contests = contestService.listContests(DifficultyLevel.valueOf(tokens.get(1)));
        } else {
            throw new IllegalArgumentException("Usage: LIST_CONTEST [<difficultyLevel>]");
        }
        System.out.println(contests);
    }
    
} 