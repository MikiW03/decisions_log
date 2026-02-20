package service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import model.Decision;
import repository.DecisionRepository;
import repository.criteria.SearchCriteria;

public class TestDecisionRepository implements DecisionRepository {
    private final Map<Long, Decision> decisions = new HashMap<>();
    private static Long id = (long) 0;

    @Override
    public Decision save(Decision decision) {
        decisions.put(id, decision);
        decision.setId(id++);
        return decision;
    }

    @Override
    public Optional<Decision> getById(Long id) {
        return Optional.ofNullable(decisions.get(id));
    }

    @Override
    public List<Decision> getAll() {
        return new ArrayList<>(decisions.values());
    }

    @Override
    public List<Decision> getBy(SearchCriteria criteria) {
        return decisions.values().stream()
                .filter(d -> matches(d, criteria))
                .toList();
    }

    @Override
    public boolean delete(Long id) {
        return decisions.remove(id) != null;
    }

    @Override
    public void close() {
        decisions.clear();
    }

    private boolean matches(Decision decision, SearchCriteria criteria) {
        if (criteria.person() != null && !decision.getPerson().equals(criteria.person())) {
            return false;
        }
        if (criteria.importanceLevel() != null && !decision.getImportanceLevel().equals(criteria.importanceLevel())) {
            return false;
        }
        if (criteria.tags() != null && !decision.getTags().containsAll(criteria.tags())) {
            return false;
        }
        if (criteria.date() != null) {
            var date = decision.getDate();
            var dateCriteria = criteria.date();
            return !date.isBefore(dateCriteria.from()) &&
                    !date.isAfter(dateCriteria.to());
        }
        return true;
    }
}