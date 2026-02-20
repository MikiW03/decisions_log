package actions;

import service.DecisionService;
import service.dto.DecisionShortDto;

import java.util.List;

public class ListDecisionsAction implements MenuAction {
    private final DecisionService service;
    public ListDecisionsAction(DecisionService service) {
        this.service = service;
    }

    @Override
    public void execute() {
        List<DecisionShortDto> decisions = service.getAll();

        System.out.println("\nDecisions: ");
        for(DecisionShortDto decision : decisions){
            System.out.println(decision.getString());
        }
    }

    @Override
    public String getName() {
        return "List all decisions";
    }

}
