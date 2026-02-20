package service.dto;

import model.ImportanceLevel;

import java.time.LocalDateTime;
import java.util.Set;

public class DecisionDetailsDto {
    private Long id;
    private LocalDateTime date;
    private String person;
    private ImportanceLevel importanceLevel;
    private Set<String> tags;
    private String description;
    private String formattedDate;
    private String daysAgo;

    public DecisionDetailsDto(Long id, LocalDateTime date, String person, ImportanceLevel importanceLevel, Set<String> tags, String description, String formattedDate, String daysAgo) {
        this.id = id;
        this.date = date;
        this.person = person;
        this.importanceLevel = importanceLevel;
        this.tags = tags;
        this.description = description;
        this.formattedDate = formattedDate;
        this.daysAgo = daysAgo;
    }


    public String getString(){
        return String.format("\n-----------------------------\nDate: %s\n%s\n\nImportance Level: %s\nID: %d.\nPerson name: %s\nDescription: %s\n\nTags: %s\n-----------------------------" +
                "", formattedDate, daysAgo, importanceLevel.name(), id, person, description, tags.toString());
    }

    public Long getId() { return id; }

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

    public String getFormattedDate() {
        return formattedDate;
    }

    public String getDaysAgo() {
        return daysAgo;
    }
}
