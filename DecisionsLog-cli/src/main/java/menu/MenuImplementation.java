package menu;
import actions.MenuAction;

import java.util.List;
import java.util.Scanner;

public class MenuImplementation implements Menu {
    private final List<MenuAction> actions;
    private final Scanner scanner;

    public MenuImplementation(List<MenuAction> actions, Scanner scanner) {
        this.actions = actions;
        this.scanner = scanner;
    }

    @Override
    public void display() {
        boolean running = true;

        while (running) {
            System.out.println("\n=== MENU ===");
            for (int i = 0; i < actions.size(); i++) {
                System.out.println((i + 1) + ". " + actions.get(i).getName());
            }
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());
                if (choice == 0) {
                    System.out.println("Bye!");
                    running = false;
                } else if (choice > 0 && choice <= actions.size()) {
                    actions.get(choice - 1).execute();
                } else {
                    System.out.println("Invalid option number. Try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("It's not a number!");
            }
        }
    }
}
