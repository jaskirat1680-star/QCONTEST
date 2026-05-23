package com.crio.qcontest.commands;

import java.util.List;
import java.util.stream.Collectors;
import com.crio.qcontest.entities.Contestant;
import com.crio.qcontest.entities.Question;
import com.crio.qcontest.services.ContestService;

public class ContestHistoryCommand implements ICommand {

    private final ContestService contestService;

    public ContestHistoryCommand(ContestService contestService) {
        this.contestService = contestService;
    }

    @Override
    public void invoke(List<String> tokens) {
               if (tokens.size() != 2) {
            throw new IllegalArgumentException("Usage: CONTEST_HISTORY,<contestId>");
        }

        Long contestId = Long.valueOf(tokens.get(1));
        List<Contestant> contestants = contestService.contestHistory(contestId);

        for (Contestant contestant : contestants) {
            String username = contestant.getUser().getName();
            int score = contestant.getTotalScore();
            List<Long> questionIds = contestant.getSolvedQuestions().stream()
                                               .map(Question::getId)
                                               .collect(Collectors.toList());

            System.out.print(username + " : " + score + " [");
            for (int i = 0; i < questionIds.size(); i++) {
                System.out.print(questionIds.get(i));
                if (i < questionIds.size() - 1) {
                    System.out.print(",");
                }
            }
            System.out.println("]");
        }
    }
}
