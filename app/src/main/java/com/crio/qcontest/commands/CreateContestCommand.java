package com.crio.qcontest.commands;

import java.util.List;

import com.crio.qcontest.entities.Contest;
import com.crio.qcontest.entities.DifficultyLevel;
import com.crio.qcontest.services.ContestService;

public class CreateContestCommand implements ICommand {

    private final ContestService contestService; 

    public CreateContestCommand(ContestService contestService) {
        this.contestService = contestService;
    }

    @Override
    public void invoke(List<String> tokens) {
        if (tokens.size() != 5) {
            throw new IllegalArgumentException("Usage: CREATE_CONTEST,<contestName>,<difficultyLevel>,<creatorUserId>,<numberOfQuestions>");
        }

        String contestName = tokens.get(1);
        DifficultyLevel level = DifficultyLevel.valueOf(tokens.get(2).toUpperCase());
        Long userId = Long.parseLong(tokens.get(3));
        Integer numberOfQuestions = Integer.parseInt(tokens.get(4));

        Contest contest = contestService.createContest(contestName, level, userId, numberOfQuestions);
        System.out.println("Contest Id: " + contest.getId());
    }
}
    