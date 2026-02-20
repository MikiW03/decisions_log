package repository.criteria;

import java.time.LocalDateTime;

public record DateCriteria(
        LocalDateTime from,
        LocalDateTime to
) {
    public static DateCriteria singleDay(LocalDateTime date) {
        LocalDateTime startOfDay = date.toLocalDate().atStartOfDay();
        LocalDateTime endOfDay = startOfDay.plusDays(1).minusNanos(1);
        return new DateCriteria(startOfDay, endOfDay);
    }
}
