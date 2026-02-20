package repository.criteria;

import java.util.Set;

import model.ImportanceLevel;

public class SearchCriteriaBuilder {
    private String person;
    private Set<String> tags;
    private ImportanceLevel importanceLevel;
    private DateCriteria date;

    public SearchCriteriaBuilder setPerson(String person) {
        this.person = person;
        return this;
    }

    public SearchCriteriaBuilder setTags(Set<String> tags) {
        this.tags = tags != null ? Set.copyOf(tags) : null;
        return this;
    }

    public SearchCriteriaBuilder setImportanceLevel(ImportanceLevel level) {
        this.importanceLevel = level;
        return this;
    }

    public SearchCriteriaBuilder setDate(DateCriteria date) {
        this.date = date;
        return this;
    }

    public SearchCriteria build() {
        return new SearchCriteria(person, tags, importanceLevel, date);
    }
}