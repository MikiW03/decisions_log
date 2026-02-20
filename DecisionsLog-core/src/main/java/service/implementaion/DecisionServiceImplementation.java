package service.implementaion;

import model.Decision;
import model.ImportanceLevel;
import repository.DecisionRepository;
import repository.criteria.DateCriteria;
import repository.criteria.SearchCriteria;
import service.DecisionService;
import service.command.CreateDecisionCommand;
import service.dto.DecisionDetailsDto;
import service.dto.DecisionShortDto;
import service.mapper.DecisionMapper;
import service.query.SearchDecisionQuery;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class DecisionServiceImplementation implements DecisionService {
    private final DecisionRepository repository;
    private final DecisionMapper mapper;
    public DecisionServiceImplementation(DecisionRepository repository) {
        this.repository = repository;
        this.mapper = new DecisionMapper();
    }

    @Override
    public Decision createDecision(CreateDecisionCommand command) {
        Decision decision = Decision.builder()
                .setDate(command.date())
                .setPerson(command.person())
                .setImportanceLevel(command.importanceLevel())
                .setTags(command.tags())
                .setDescription(command.description())
                .build();

        return repository.save(decision);
    }

    @Override
    public Optional<DecisionDetailsDto> getById(Long id) {
        Optional<Decision> decision = repository.getById(id);
        return decision.map(mapper::decisionToDetailsDto);
    }

    @Override
    public List<DecisionShortDto> getAll() {
        return repository.getAll().stream()
                .map(mapper::decisionToShortDto).toList();
    }

    @Override
    public List<DecisionShortDto> search(SearchDecisionQuery query) {
        SearchCriteria criteria = SearchCriteria.builder()
                .setPerson(query.person())
                .setTags(query.tags())
                .setImportanceLevel(query.importanceLevel())
                .setDate(query.dateFrom() != null && query.dateTo() != null
                        ? new DateCriteria(query.dateFrom(), query.dateTo())
                        : null)
                .build();

        return repository.getBy(criteria).stream()
                .map(mapper::decisionToShortDto).toList();
    }

    @Override
    public boolean delete(Long id) {
        return repository.delete(id);
    }

    @Override
    public void close() {
        repository.close();
    }
}
