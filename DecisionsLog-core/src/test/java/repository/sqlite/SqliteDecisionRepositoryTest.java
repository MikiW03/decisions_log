package repository.sqlite;

import model.Decision;
import model.ImportanceLevel;
import org.assertj.core.api.Assert;
import repository.DecisionRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repository.criteria.DateCriteria;
import repository.criteria.SearchCriteria;

class SqliteDecisionRepositoryTest {
    private static final String TEST_DB_PATH = "target/db-test/decisions-test.db";
    private DecisionRepository repository;

    @BeforeEach
    void setUp() {
        try {
            Files.deleteIfExists(Paths.get(TEST_DB_PATH));
            Files.createDirectories(Paths.get(TEST_DB_PATH).getParent());
        } catch (IOException e) {
            throw new RuntimeException("Failed to prepare test database", e);
        }
        repository = new SqliteDecisionRepository(TEST_DB_PATH);
    }

    @AfterEach
    void tearDown() {
        repository.close();
    }

    @Test
    void save() {
        Set<String> tags = new HashSet<>();
        tags.add("test1");
        tags.add("test2");
        Decision decision = Decision.builder()
                .setDate(LocalDateTime.now())
                .setPerson("John Doe")
                .setDescription("test")
                .setImportanceLevel(ImportanceLevel.MEDIUM)
                .setTags(tags)
                .build();

        Decision saved = repository.save(decision);

        assertThat(saved).satisfies(d -> {
                assertThat(d.getId()).isNotNull();
                assertThat(d.getTags()).isNotEmpty();
            }
        );

        Decision decision2 = Decision.builder()
                .setDate(LocalDateTime.now())
                .setPerson("John Doe")
                .setDescription("test")
                .setImportanceLevel(ImportanceLevel.LOW)
                .build();

        Decision saved2 = repository.save(decision2);

        assertThat(saved2).satisfies(d -> {
                    assertThat(d.getId()).isNotNull();
                    assertThat(d.getTags()).isEmpty();
                }
        );

        Optional<Decision> retrieved = repository.getById(saved.getId());
        Optional<Decision> retrieved2 = repository.getById(saved2.getId());

        assertThat(retrieved).isNotEmpty();
        assertThat(retrieved2).isNotEmpty();
    }

    @Test
    void getBy() {
    }

    @Test
    void getById() {
        Optional<Decision> decision = repository.getById(Long.parseLong("1"));

        assertThat(decision).isNotNull();

        Optional<Decision> nonExistentDecision = repository.getById(Long.parseLong("1134238942343234432"));

        assertThat(nonExistentDecision).isEmpty();

    }

    @Test
    void getAll() {
        Set<String> tags = new HashSet<>();
        tags.add("tes");
        tags.add("tes2");
        Decision decision = Decision.builder()
                .setDate(LocalDateTime.now())
                .setPerson("Anne")
                .setDescription("test3")
                .setImportanceLevel(ImportanceLevel.MEDIUM)
                .setTags(tags)
                .build();

        Decision saved = repository.save(decision);

        assertThat(saved).satisfies(d -> {
                    assertThat(d.getId()).isNotNull();
                    assertThat(d.getTags()).isNotEmpty();
                }
        );

        Decision decision2 = Decision.builder()
                .setDate(LocalDateTime.now())
                .setPerson("Janine Doe")
                .setDescription("test2")
                .setImportanceLevel(ImportanceLevel.LOW)
                .build();

        Decision saved2 = repository.save(decision2);

        List<Decision> decisions = repository.getAll();

        assertThat(decisions).isNotEmpty().allSatisfy(d ->{
                assertThat(d.getId()).isNotNull();
            }
        );
    }

    @Test
    void delete() {
        Decision decision = Decision.builder()
                .setDate(LocalDateTime.now())
                .setPerson("John Doe")
                .setImportanceLevel(ImportanceLevel.HIGH)
                .setTags(Set.of("test"))
                .setDescription("Test decision")
                .build();
        Decision saved = repository.save(decision);

        Optional<Decision> saved_retrieved = repository.getById(saved.getId());
        boolean deleted = repository.delete(saved.getId());
        Optional<Decision> retrieved = repository.getById(saved.getId());

        assertThat(deleted).isTrue();
        assertThat(saved_retrieved).isNotEmpty();
        assertThat(retrieved).isEmpty();
    }

    @Test
    void shouldFindBySearchCriteria() {
        Decision decision1 = Decision.builder()
                .setDate(LocalDateTime.now())
                .setPerson("Jane Emily")
                .setImportanceLevel(ImportanceLevel.HIGH)
                .setTags(Set.of("database", "performance"))
                .setDescription("Decision 1")
                .build();

        Decision decision2 = Decision.builder()
                .setDate(LocalDateTime.now())
                .setPerson("Jane Doe")
                .setImportanceLevel(ImportanceLevel.LOW)
                .setTags(Set.of("database"))
                .setDescription("Decision 2")
                .build();

        repository.save(decision1);
        repository.save(decision2);

        SearchCriteria criteria = SearchCriteria.builder()
                .setPerson("Emily")
                .setTags(Set.of("database", "performance"))
                .build();

        List<Decision> found = repository.getBy(criteria);

        assertThat(found).isNotEmpty().allSatisfy(d -> {
                assertThat(d.getPerson()).contains("Emily");
                assertThat(d.getTags()).contains("database");
                assertThat(d.getTags()).contains("performance");
            }
        );
    }

    @Test
    void shouldFindByDateRange() {
        LocalDateTime yesterday = LocalDateTime.now().minusDays(1);
        LocalDateTime tomorrow = LocalDateTime.now().plusDays(1);

        Decision decision = Decision.builder()
                .setDate(LocalDateTime.now())
                .setPerson("John Doe")
                .setImportanceLevel(ImportanceLevel.HIGH)
                .setTags(Set.of("test"))
                .setDescription("Test decision")
                .build();

        repository.save(decision);

        SearchCriteria criteria = SearchCriteria.builder()
                .setDate(new DateCriteria(yesterday, tomorrow))
                .build();

        List<Decision> found = repository.getBy(criteria);

        assertThat(found).allSatisfy(d -> {
            assertThat(d.getDate().isBefore(tomorrow)).isTrue();
            assertThat(d.getDate().isAfter(yesterday)).isTrue();
        });
    }

    @Test
    void shouldFindByImportanceLevel() {
        Decision decision = Decision.builder()
                .setDate(LocalDateTime.now())
                .setPerson("John Doe")
                .setImportanceLevel(ImportanceLevel.HIGH)
                .setTags(Set.of("test"))
                .setDescription("Test decision")
                .build();

        repository.save(decision);

        SearchCriteria criteria = SearchCriteria.builder()
                .setImportanceLevel(ImportanceLevel.HIGH)
                .build();

        List<Decision> found = repository.getBy(criteria);

        assertThat(found).isNotEmpty().allSatisfy(d -> {
                assertThat(d.getImportanceLevel()).isEqualTo(ImportanceLevel.HIGH);
            }
        );

    }
}