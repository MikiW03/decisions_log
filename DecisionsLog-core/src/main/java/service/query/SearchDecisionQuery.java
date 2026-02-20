package service.query;

import java.time.LocalDateTime;
import java.util.Set;

import model.ImportanceLevel;

public record SearchDecisionQuery(
        String person,
        Set<String> tags,
        ImportanceLevel importanceLevel,
        LocalDateTime dateFrom,
        LocalDateTime dateTo
) {
    public SearchDecisionQuery {
        if (tags == null) {
            tags = Set.of();
        }
    }

    public static SearchDecisionQueryBuilder builder(){
        return new SearchDecisionQueryBuilder();
    }
}
