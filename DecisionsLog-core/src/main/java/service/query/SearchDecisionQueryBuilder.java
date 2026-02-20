package service.query;

import model.ImportanceLevel;

import java.time.LocalDateTime;
import java.util.Set;

public class SearchDecisionQueryBuilder {
    private String person;
    private Set<String> tags;
    private ImportanceLevel importanceLevel;
    private LocalDateTime dateFrom;
    private LocalDateTime dateTo;


    public SearchDecisionQueryBuilder setPerson(String person) {
        this.person = person;
        return this;
    }

    public SearchDecisionQueryBuilder setTags(Set<String> tags) {
        this.tags = tags;
        return this;
    }

    public SearchDecisionQueryBuilder setImportanceLevel(ImportanceLevel importanceLevel) {
        this.importanceLevel = importanceLevel;
        return this;
    }

    public SearchDecisionQueryBuilder setDateFrom(LocalDateTime dateFrom) {
        this.dateFrom = dateFrom;
        return this;
    }

    public SearchDecisionQueryBuilder setDateTo(LocalDateTime dateTo) {
        this.dateTo = dateTo;
        return this;
    }

    public SearchDecisionQuery build(){
        return new SearchDecisionQuery(
                person,
                tags,
                importanceLevel,
                dateFrom,
                dateTo
        );
    }
}
