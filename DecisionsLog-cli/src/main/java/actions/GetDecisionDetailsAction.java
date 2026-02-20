package actions;

import parser.InputParser;
import service.DecisionService;
import service.dto.DecisionDetailsDto;

import java.util.Optional;
import java.util.Scanner;

public class GetDecisionDetailsAction implements MenuAction {
    private final DecisionService service;
    private final InputParser inputParser;

    public GetDecisionDetailsAction(DecisionService service, InputParser inputParser) {
        this.service = service;
        this.inputParser = inputParser;
    }

    @Override
    public void execute() {
        Long id = inputParser.getId("Type decision ID: ", false);
        Optional<DecisionDetailsDto> decision = service.getById(id);
        if (decision.isPresent()) {
            System.out.println(decision.get().getString());
        } else {
            System.out.println("Couldn't find a decision with this ID");
        }
    }

    @Override
    public String getName() {
        return "Get decision details";
    }
}
