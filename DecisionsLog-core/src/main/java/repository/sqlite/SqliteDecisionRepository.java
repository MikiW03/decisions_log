package repository.sqlite;

import model.Decision;
import repository.DecisionRepository;
import repository.criteria.SearchCriteria;
import repository.exception.RepositoryException;
import repository.sqlite.mapper.SqliteDecisionMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class SqliteDecisionRepository implements DecisionRepository {
    private final Connection connection;
    private final SqliteDecisionQueries queries;
    private final SqliteDecisionMapper mapper;
    public SqliteDecisionRepository(String dbPath) {
        try {
            Path path = Paths.get(dbPath);
            Files.createDirectories(path.getParent());

            this.connection = DriverManager.getConnection("jdbc:sqlite:" + dbPath);
            this.mapper = new SqliteDecisionMapper();
            this.queries = new SqliteDecisionQueries(connection, mapper);
            this.queries.createSchema();
        } catch (IOException | SQLException e) {
            throw new RepositoryException("Failed to initialize repository", e);
        }
    }

    @Override
    public Decision save(Decision decision) {
        try {
            return queries.save(decision);
        } catch (SQLException e) {
            throw new RepositoryException("Failed to save decision", e);
        }
    }

    @Override
    public List<Decision> getBy(SearchCriteria criteria) {
        try {
            return queries.getBy(criteria);
        } catch (SQLException e) {
            throw new RepositoryException("Failed to retrieve decisions", e);
        }
    }

    @Override
    public Optional<Decision> getById(Long id) {
        try {
            return queries.getById(id);
        } catch (SQLException e) {
            throw new RepositoryException("Failed to retrieve decision", e);
        }
    }

    @Override
    public List<Decision> getAll() {
        try {
            return queries.getAll();
        } catch (SQLException e) {
            throw new RepositoryException("Failed to retrieve decisions", e);
        }
    }

    @Override
    public boolean delete(Long id) {
        try {
            return queries.delete(id);
        } catch (SQLException e) {
            throw new RepositoryException("Failed to retrieve decisions", e);
        }
    }

    @Override
    public void close() {
        try {
            connection.close();
        } catch (SQLException e) {
            throw new RepositoryException("Failed to close database connection", e);
        }
    }
}
