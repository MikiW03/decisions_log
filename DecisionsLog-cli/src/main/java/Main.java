import actions.CreateDecisionAction;
import actions.DeleteDecisionAction;
import actions.GetDecisionDetailsAction;
import actions.ListDecisionsAction;
import menu.Menu;
import menu.MenuImplementation;
import actions.SearchDecisionAction;
import parser.InputParser;
import repository.DecisionRepository;
import repository.sqlite.SqliteDecisionRepository;
import service.DecisionService;
import service.implementaion.DecisionServiceImplementation;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DecisionRepository repository = new SqliteDecisionRepository("target/db/decisions.db");
        DecisionService service = new DecisionServiceImplementation(repository);

        Scanner scanner = new Scanner(System.in);
        InputParser inputParser = new InputParser(scanner);

        Menu menuImplementation = new MenuImplementation(Arrays.asList(
                new ListDecisionsAction(service),
                new GetDecisionDetailsAction(service, inputParser),
                new DeleteDecisionAction(service, inputParser),
                new CreateDecisionAction(service, inputParser),
                new SearchDecisionAction(service, inputParser)
        ), scanner);

        menuImplementation.display();

        scanner.close();
        service.close();
    }
}
