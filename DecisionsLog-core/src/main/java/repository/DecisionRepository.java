package repository;

import java.util.List;
import java.util.Optional;

import model.Decision;
import repository.criteria.SearchCriteria;

public interface DecisionRepository extends AutoCloseable {
    Decision save(Decision decision);
    List<Decision> getBy(SearchCriteria criteria);
    Optional<Decision> getById(Long id);
    List<Decision> getAll();
    boolean delete(Long id);

    @Override
    void close();
}