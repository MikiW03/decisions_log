package actions;

import parser.InputParser;
import service.DecisionService;

import java.util.Scanner;

public class DeleteDecisionAction implements MenuAction{
    private final DecisionService service;
    private final InputParser inputParser;
    public DeleteDecisionAction(DecisionService service, InputParser inputParser) {
        this.service = service;
        this.inputParser = inputParser;
    }

    @Override
    public void execute() {
            Long id = inputParser.getId("Type id of decision you want to delete: ", false);
            boolean deleted = service.delete(id);

            if (deleted) {
                System.out.println("Deleted successfully");
            } else {
                System.out.println("Deletion unsuccessful");
            }
    }

    @Override
    public String getName() {
        return "Delete decision";
    }
}
