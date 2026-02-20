package actions;

import actions.MenuAction;
import model.ImportanceLevel;
import parser.InputParser;
import service.DecisionService;
import service.dto.DecisionShortDto;
import service.query.SearchDecisionQuery;
import service.query.SearchDecisionQueryBuilder;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;
import java.util.Set;


public class SearchDecisionAction implements MenuAction {
    private final DecisionService service;
    private final InputParser inputParser;
    public SearchDecisionAction(DecisionService service, InputParser inputParser) {
        this.service = service;
        this.inputParser = inputParser;
    }

    @Override
    public void execute() {
        SearchDecisionQueryBuilder searchDecisionQueryBuilder = SearchDecisionQuery.builder();

        System.out.println("You may leave any field empty to ignore specific query");
        String person = inputParser.getPerson("Type a name of a person you want to find: ", true);
        searchDecisionQueryBuilder.setPerson(person);

        ImportanceLevel importanceLevel = inputParser.getImportanceLevel("Type an importance of a decision you want to find (LOW, MEDIUM, HIGH): ", true);
        searchDecisionQueryBuilder.setImportanceLevel(importanceLevel);

        Set<String> tags = inputParser.getTags("Type a set of tags you want to search for (separated by space): ");
        searchDecisionQueryBuilder.setTags(tags);

        LocalDateTime dateFrom = inputParser.getDate("Type date you want searched decisions to be AFTER (yyyy-MM-dd HH:mm; you may leave hours and minutes): ");
        searchDecisionQueryBuilder.setDateFrom(dateFrom);

        LocalDateTime dateTo = inputParser.getDate("Type date you want searched decisions to be BEFORE (yyyy-MM-dd HH:mm; you may leave hours and minutes): ");
        searchDecisionQueryBuilder.setDateTo(dateTo);

        SearchDecisionQuery searchDecisionQuery = searchDecisionQueryBuilder.build();
        List<DecisionShortDto> decisions = service.search(searchDecisionQuery);

        System.out.println("Matching decisions: ");
        for(DecisionShortDto decision : decisions){
            System.out.println(decision.getString());
        }
    }

    @Override
    public String getName() {
        return "Search for specific decisions";
    }
}
