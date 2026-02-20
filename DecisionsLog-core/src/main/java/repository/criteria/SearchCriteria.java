package repository.criteria;

import model.DecisionBuilder;
import model.ImportanceLevel;

import java.util.Set;

public record SearchCriteria(
        String person,
        Set<String> tags,
        ImportanceLevel importanceLevel,
        DateCriteria date
) {
    public static SearchCriteriaBuilder builder() {
        return new SearchCriteriaBuilder();
    }
}