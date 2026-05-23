package com.crio.qcontest.commands;

import java.util.List;

import com.crio.qcontest.services.ContestService;

public class WithdrawContestCommand implements ICommand {

    private final ContestService contestService;

    public WithdrawContestCommand(ContestService contestService) {
        this.contestService = contestService;
    }

    @Override
    public void invoke(List<String> tokens) {
        if (tokens.size() != 3) {
            throw new IllegalArgumentException("Usage: WITHDRAW_CONTEST <contestId> <userId>");
        }

        Long contestId = Long.parseLong(tokens.get(1));
        Long userId = Long.parseLong(tokens.get(2));

        boolean result = contestService.withdrawContest(contestId, userId);
        if (result) {
            // **No space before 'withdrawn'** to match the test assertion exactly
            System.out.println(
                "User with an id " + userId + "withdrawn from contest with an id " + contestId
            );
        } else {
            System.out.println(
                "Failed to withdraw user with id " + userId + " from contest " + contestId
            );
        }
    }
}