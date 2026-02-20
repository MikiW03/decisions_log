package service.dto;

import model.ImportanceLevel;

import java.time.LocalDateTime;
import java.util.Set;

public class DecisionShortDto {
    private Long id;
    private String person;
    private ImportanceLevel importanceLevel;
    private String shortDescription;
    private String formattedDate;
    private Set<String> topTags;

    public DecisionShortDto(Long id, String person, ImportanceLevel importanceLevel, String shortDescription, String formattedDate, Set<String> topTags) {
        this.id = id;
        this.person = person;
        this.importanceLevel = importanceLevel;
        this.shortDescription = shortDescription;
        this.formattedDate = formattedDate;
        this.topTags = topTags;
    }

    public String getString(){
        return String.format("%3s | %d. | %s | %s | %s | %s", importanceLevel.toString(), id, formattedDate, person, topTags, shortDescription);

    }

    public Long getId() { return id; }

    public String getPerson() {
        return person;
    }

    public ImportanceLevel getImportanceLevel() {
        return importanceLevel;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public String getFormattedDate() {
        return formattedDate;
    }

    public Set<String> getTopTags() {
        return topTags;
    }
}
