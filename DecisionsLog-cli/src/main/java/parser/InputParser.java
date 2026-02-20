package parser;

import model.ImportanceLevel;
import repository.sqlite.SqliteQueries;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class InputParser {
    Scanner scanner;
    public InputParser(Scanner scanner){
        this.scanner = scanner;
    }

    public Long getId(String question, boolean optional){
        while(true)
            try {
                System.out.println(question);
                String input = scanner.nextLine().strip();
                if(optional && input.isBlank()) return null;

                return Long.parseLong(input);
            } catch (Exception e) {
                System.out.println("Invalid input");
            }
    }

    public String getPerson(String question, boolean optional){
        String person;

        while(true) {
            System.out.println(question);
            person = scanner.nextLine().strip();

            if(optional && person.isBlank()) return null;
            if(!person.strip().isBlank()) return person;

            System.out.println("Invalid input");
        }
    }
    public ImportanceLevel getImportanceLevel(String question, boolean optional){
        while(true) {
            System.out.println(question);

            try {
                String input = scanner.nextLine().strip();
                if(optional && input.isBlank()) return null;
                return ImportanceLevel.valueOf(input);
            } catch (Exception e) {
                System.out.println("Invalid input");
            }
        }
    }

    public LocalDateTime getDate(String question) {
        while(true) {
            System.out.println(question);

            try {
                String input = scanner.nextLine().strip();
                if(input.isBlank()) return null;

                String[] date_time = input.split(" ");
                String date = date_time[0];
                String time = "";
                if(date_time.length > 1) {
                    time = input.split(" ")[1];
                }

                int year = Integer.parseInt(date.split("-")[0]);
                int month = Integer.parseInt(date.split("-")[1]);
                int day = Integer.parseInt(date.split("-")[2]);

                int hour = 0;
                int minute = 0;
                if (!time.strip().isBlank()){
                    hour = Integer.parseInt(time.split(":")[0]);
                    minute = Integer.parseInt(time.split(":")[1]);
                }
                return LocalDateTime.of(year, month, day, hour, minute);
            } catch (Exception e) {
                System.out.println("Invalid input");
            }
        }
    }

    public String getDescription(String question) {
        String description;

        while(true) {
            System.out.println(question);
            description = scanner.nextLine().strip();

            if(!description.strip().isBlank()) return description;

            System.out.println("Invalid input");
        }
    }

    public Set<String> getTags(String question) {
        while(true){
            try {
                System.out.println(question);
                String input = scanner.nextLine().strip();

                if(input.isBlank()) return Set.of();
                return Set.of(input.split(" "));
            } catch (Exception e) {
                System.out.println("Invalid input");
            }
        }
    }

    public boolean getY_N(String question) {
        String input;

        while(true) {
            System.out.println(question);
            input = scanner.nextLine().strip();

            if(input.equals("Y")) return true;
            else if(input.equals("N")) return false;

            System.out.println("Invalid input");
        }
    }
}
