package service.command;

import java.time.LocalDateTime;
import java.util.Set;

import model.ImportanceLevel;

public record CreateDecisionCommand(
        String person,
        ImportanceLevel importanceLevel,
        Set<String> tags,
        LocalDateTime date,
        String description
) {
    public CreateDecisionCommand {
        if (person == null || person.isBlank()) {
            throw new IllegalArgumentException("Person cannot be null or blank");
        }
        if (importanceLevel == null) {
            throw new IllegalArgumentException("Importance level cannot be null");
        }
        if (tags == null) {
            tags = Set.of();
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description cannot be null or blank");
        }
        if (date == null) {
            date = LocalDateTime.now();
        }
    }

    public static CreateDecisionCommandBuilder builder(){
        return new CreateDecisionCommandBuilder();
    }
}
