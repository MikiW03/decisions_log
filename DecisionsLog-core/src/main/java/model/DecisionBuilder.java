package model;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class DecisionBuilder {
    private Long id;
    private LocalDateTime date;
    private String person;
    private ImportanceLevel importanceLevel;
    private Set<String> tags = new HashSet<>();
    private String description;

    public DecisionBuilder setId(Long id){
        this.id = id;
        return this;
    }

    public DecisionBuilder setDate(LocalDateTime date){
        this.date = date;
        return this;
    }

    public DecisionBuilder setPerson(String person){
        this.person = person;
        return this;
    }

    public DecisionBuilder setImportanceLevel(ImportanceLevel importanceLevel){
        this.importanceLevel = importanceLevel;
        return this;
    }

    public DecisionBuilder setTags(Set<String> tags){
        this.tags = new HashSet<>(tags);
        return this;
    }

    public DecisionBuilder setDescription(String description){
        this.description = description;
        return this;
    }

    public Decision build(){
        return new Decision(
                id,
                Objects.requireNonNull(date, "Date cannot be null"),
                Objects.requireNonNull(person, "Person cannot be null"),
                Objects.requireNonNull(importanceLevel, "Importance level cannot be null"),
                Set.copyOf(tags),
                Objects.requireNonNull(description, "Description cannot be null")
        );
    }

}
