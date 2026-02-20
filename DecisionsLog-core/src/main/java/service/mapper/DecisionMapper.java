package service.mapper;

import model.Decision;
import model.ImportanceLevel;
import service.dto.DecisionDetailsDto;
import service.dto.DecisionShortDto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.HashSet;
import java.util.Set;

public class DecisionMapper {
    public DecisionShortDto decisionToShortDto(Decision decision){
        return new DecisionShortDto(
            decision.getId(),
            decision.getPerson(),
            decision.getImportanceLevel(),
            truncateDescription(decision.getDescription(), 50),
            formatDateRelative(decision.getDate()),
            new HashSet<>(decision.getTags().stream()
                .limit(3).toList())
        );
    }

    public DecisionDetailsDto decisionToDetailsDto(Decision decision){
        return new DecisionDetailsDto(
            decision.getId(),
            decision.getDate(),
            decision.getPerson(),
            decision.getImportanceLevel(),
            decision.getTags(),
            decision.getDescription(),
            formatDateFull(decision.getDate()),
            formatDateRelative(decision.getDate())
        );
    }

    private String truncateDescription(String desc, int length) {
        if (desc.length() <= length) return desc;
        return desc.substring(0, length - 3) + "...";
    }

    private String formatDateRelative(LocalDateTime date) {
        long days = ChronoUnit.DAYS.between(date, LocalDateTime.now());
        if (days == 0) return "today";
        if (days == 1) return "yesterday";
        if (days < 0) return "in " + Math.abs(days) + " days";
        return days + " days ago";
    }

    private String formatDateFull(LocalDateTime date) {
        return date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy, HH:mm"));
    }
}
