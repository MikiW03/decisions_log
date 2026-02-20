package service;

import model.Decision;
import model.ImportanceLevel;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repository.DecisionRepository;
import service.command.CreateDecisionCommand;
import service.dto.DecisionDetailsDto;
import service.dto.DecisionShortDto;
import service.implementaion.DecisionServiceImplementation;
import service.query.SearchDecisionQuery;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.within;

class DecisionServiceImplementationTest {
    private static final String TEST_DB_PATH = "target/db-test/decisions-test.db";
    DecisionRepository repository;
    DecisionService service;

    @BeforeEach
    void setUp() {
        repository = new TestDecisionRepository();
        service = new DecisionServiceImplementation(repository);
    }

    @AfterEach
    void tearDown() {
        repository.close();
    }

    @Test
    void createDecision() {
        CreateDecisionCommand commandWithDate = CreateDecisionCommand.builder()
                .setPerson("Annie")
                .setDescription("something")
                .setImportanceLevel(ImportanceLevel.HIGH)
                .setTags(Set.of("test_tag"))
                .setDate(LocalDateTime.of(2023, 12, 16, 19, 23))
                .build();

        Decision decisionWithDate = service.createDecision(commandWithDate);

        LocalDateTime before = LocalDateTime.now();;
        CreateDecisionCommand commandWithDefaultDate = CreateDecisionCommand.builder()
                .setPerson("Annie")
                .setDescription("something")
                .setImportanceLevel(ImportanceLevel.HIGH)
                .build();

        Decision decisionWithDefaultDate = service.createDecision(commandWithDefaultDate);
        LocalDateTime after = LocalDateTime.now();

        assertThat(decisionWithDate.getPerson()).isEqualTo(commandWithDate.person());
        assertThat(decisionWithDate.getImportanceLevel()).isEqualTo(commandWithDate.importanceLevel());
        assertThat(decisionWithDate.getTags()).containsExactlyInAnyOrderElementsOf(commandWithDate.tags());
        assertThat(decisionWithDate.getDescription()).isEqualTo(commandWithDate.description());
        assertThat(decisionWithDate.getDate()).isEqualTo(LocalDateTime.of(2023, 12, 16, 19, 23));
        assertThat(decisionWithDefaultDate.getDate())
                .isAfterOrEqualTo(before)
                .isBeforeOrEqualTo(after);
    }

    @Test
    void shouldNotCreateDecisionWithInvalidData() {
        assertThatThrownBy(() ->
                CreateDecisionCommand.builder()
                        .setImportanceLevel(ImportanceLevel.HIGH)
                        .setTags(Set.of())
                        .setDescription("desc")
                        .build()
        ).isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() ->
                CreateDecisionCommand.builder()
                        .setPerson("")
                        .setImportanceLevel(ImportanceLevel.HIGH)
                        .setTags(Set.of())
                        .setDescription("desc")
                        .build()
        ).isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() ->
                CreateDecisionCommand.builder()
                        .setPerson("John")
                        .setTags(Set.of())
                        .setDescription("desc")
                        .build()
        ).isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() ->
                CreateDecisionCommand.builder()
                        .setPerson("John")
                        .setImportanceLevel(ImportanceLevel.HIGH)
                        .setTags(Set.of())
                        .setDescription("")
                        .build()
        ).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void shouldSearchDecisions() {
        // given
        Decision decision = createTestDecision();
        repository.save(decision);

        SearchDecisionQuery query = new SearchDecisionQuery(
                decision.getPerson(),
                decision.getTags(),
                decision.getImportanceLevel(),
                LocalDateTime.now().minusDays(1),
                LocalDateTime.now().plusDays(1)
        );

        // when
        List<DecisionShortDto> found = service.search(query);

        // then
        assertThat(found)
                .hasSize(1)
                .first()
                .satisfies(d -> {
                    assertThat(d.getId()).isEqualTo(decision.getId());
                    assertThat(d.getPerson()).isEqualTo(decision.getPerson());
                });
    }

    @Test
    void shouldFindById() {
        // given
        Decision decision = createTestDecision();
        repository.save(decision);

        // when
        Optional<DecisionDetailsDto> found = service.getById(decision.getId());

        // then
        assertThat(found)
                .isPresent()
                .get()
                .satisfies(d -> assertThat(d.getId()).isEqualTo(decision.getId()));
    }

    @Test
    void shouldDeleteDecision() {
        // given
        Decision decision = createTestDecision();
        repository.save(decision);

        // when
        boolean deleted = service.delete(decision.getId());

        // then
        assertThat(deleted).isTrue();
        assertThat(service.getById(decision.getId())).isEmpty();
    }

    private Decision createTestDecision() {
        return Decision.builder()
                .setDate(LocalDateTime.now())
                .setPerson("John Doe")
                .setImportanceLevel(ImportanceLevel.HIGH)
                .setTags(Set.of("test"))
                .setDescription("Test decision")
                .build();
    }
}