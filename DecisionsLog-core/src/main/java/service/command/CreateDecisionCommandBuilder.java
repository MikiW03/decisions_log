package service.command;

import model.ImportanceLevel;

import java.time.LocalDateTime;
import java.util.Set;

public class CreateDecisionCommandBuilder {
    private String person;
    private ImportanceLevel importanceLevel;
    private Set<String> tags;
    private LocalDateTime date;
    private String description;

    public CreateDecisionCommandBuilder setPerson(String person) {
        this.person = person;
        return this;
    }

    public CreateDecisionCommandBuilder setImportanceLevel(ImportanceLevel importanceLevel) {
        this.importanceLevel = importanceLevel;
        return this;
    }

    public CreateDecisionCommandBuilder setTags(Set<String> tags) {
        this.tags = tags;
        return this;
    }

    public CreateDecisionCommandBuilder setDate(LocalDateTime date) {
        this.date = date;
        return this;
    }

    public CreateDecisionCommandBuilder setDescription(String description) {
        this.description = description;
        return this;
    }

    public CreateDecisionCommand build(){
        return new CreateDecisionCommand(
                person,
                importanceLevel,
                tags,
                date,
                description
        );
    }
}
