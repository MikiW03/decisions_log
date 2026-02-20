package actions;

import model.Decision;
import model.ImportanceLevel;
import service.DecisionService;
import service.command.CreateDecisionCommand;
import service.command.CreateDecisionCommandBuilder;
import parser.InputParser;

import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class CreateDecisionAction implements MenuAction {
    private final DecisionService service;
    private final InputParser inputParser;
    public CreateDecisionAction(DecisionService service, InputParser inputParser) {
        this.service = service;
        this.inputParser = inputParser;
    }

    @Override
    public void execute() {
        CreateDecisionCommandBuilder decisionCommandBuilder = CreateDecisionCommand.builder();

        String person = inputParser.getPerson("Name of the person connected with this decision: ", false);
        decisionCommandBuilder.setPerson(person);

        ImportanceLevel importanceLevel = inputParser.getImportanceLevel("Importance of this decision (LOW, MEDIUM, HIGH): ", false);
        decisionCommandBuilder.setImportanceLevel(importanceLevel);

        LocalDateTime date = inputParser.getDate("Set date of the decision in format yyyy-MM-dd HH:mm (you may leave hours and minutes; leave blank to use current date): ");
        decisionCommandBuilder.setDate(date);

        String description = inputParser.getDescription("Description for this decision: ");
        decisionCommandBuilder.setDescription(description);

        Set<String> tags = inputParser.getTags("Tags for this decision (separated by space): ");
        decisionCommandBuilder.setTags(tags);

        boolean save = inputParser.getY_N("Save decision? (Y or N): ");

        if(!save) {
            System.out.println("Decision not saved");
            return;
        };
        CreateDecisionCommand createDecisionCommand = decisionCommandBuilder.build();
        service.createDecision(createDecisionCommand);
        System.out.println("Decision saved");
    }

    @Override
    public String getName() {
        return "Create decision";
    }
}
