package service;

import model.Decision;
import service.command.CreateDecisionCommand;
import service.dto.DecisionDetailsDto;
import service.dto.DecisionShortDto;
import service.query.SearchDecisionQuery;

import java.util.List;
import java.util.Optional;

public interface DecisionService extends AutoCloseable {
    Decision createDecision(CreateDecisionCommand command);

    Optional<DecisionDetailsDto> getById(Long id);

    List<DecisionShortDto> getAll();

    List<DecisionShortDto> search(SearchDecisionQuery query);

    boolean delete(Long id);

    @Override
    void close();

}
