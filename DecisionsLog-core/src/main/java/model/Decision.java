package model;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

public class Decision {
    private Long id;
    private LocalDateTime date;
    private String person;
    private ImportanceLevel importanceLevel;
    private Set<String> tags;
    private String description;

    public static DecisionBuilder builder() {
        return new DecisionBuilder();
    }
    public Decision(Long id, LocalDateTime date, String person, ImportanceLevel importanceLevel, Set<String> tags, String description) {
        this.id = id;
        this.date = date;
        this.person = person;
        this.importanceLevel = importanceLevel;
        this.tags = tags;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public String getPerson() {
        return person;
    }

    public ImportanceLevel getImportanceLevel() {
        return importanceLevel;
    }

    public Set<String> getTags() {
        return tags;
    }

    public String getDescription() {
        return description;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
