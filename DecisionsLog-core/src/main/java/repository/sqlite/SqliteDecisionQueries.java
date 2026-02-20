package repository.sqlite;

import model.Decision;
import repository.criteria.SearchCriteria;
import repository.sqlite.mapper.SqliteDecisionMapper;

import java.sql.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class SqliteDecisionQueries {

    private SqliteDecisionMapper mapper;
    private Connection connection;
    DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    public SqliteDecisionQueries(Connection connection, SqliteDecisionMapper mapper) {
        this.connection = connection;
        this.mapper = mapper;
    }

    public void createSchema() throws SQLException {
        try (Statement statement = connection.createStatement()){
            statement.execute(SqliteQueries.Schema.CREATE_DECISIONS_TABLE);
            statement.execute(SqliteQueries.Schema.CREATE_TAGS_TABLE);
        }
    }

    public Decision save(Decision decision) throws SQLException{
        connection.setAutoCommit(false);
        try {
            saveDecision(decision);
            saveTags(decision.getId(), decision.getTags());
            connection.commit();
            return decision;
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }
    }

    public void saveDecision(Decision decision) throws SQLException{
        try (PreparedStatement ps = connection.prepareStatement(SqliteQueries.Decisions.INSERT, Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1, decision.getDate().format(dateFormatter));
            ps.setString(2, decision.getPerson());
            ps.setString(3, decision.getImportanceLevel().name());
            ps.setString(4, decision.getDescription());
            int affectedRows = ps.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Saving entity failed, no rows affected.");
            }

            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    decision.setId(generatedKeys.getLong(1));
                } else {
                    throw new SQLException("Saving entity failed, no ID obtained.");
                }
            }
        }
    }

    public void saveTags(Long decisionId, Set<String> tags) throws SQLException{
        try (PreparedStatement ps = connection.prepareStatement(SqliteQueries.Tags.INSERT)) {
            for(String tag : tags) {
                ps.setLong(1, decisionId);
                ps.setString(2, tag);
                int affectedRows = ps.executeUpdate();

                if (affectedRows == 0) {
                    throw new SQLException("Saving entity failed, no rows affected.");
                }
            }
        }
    }

    public boolean delete(Long id) throws SQLException {
        connection.setAutoCommit(false);
        try {
            try (PreparedStatement ps = connection.prepareStatement(SqliteQueries.Decisions.DELETE)) {
                ps.setLong(1, id);
                int deletedRows = ps.executeUpdate();
                connection.commit();
                return deletedRows > 0;
            }
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }
    }

    public List<Decision> getAll() throws SQLException {
        ArrayList<Decision> decisions = new ArrayList<>();
        try (PreparedStatement ps = connection.prepareStatement(SqliteQueries.Decisions.SELECT_ALL)){
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                Long id = Long.parseLong(rs.getString("id"));
                Set<String> tags = getTagsById(id);
                decisions.add(mapper.rsToDecision(rs, tags));
            }
        }
        return decisions;
    }

    public Optional<Decision> getById(Long decisionId) throws SQLException {
        try (PreparedStatement ps = connection.prepareStatement(SqliteQueries.Decisions.SELECT_BY_ID)){
            ps.setLong(1, decisionId);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                Set<String> tags = getTagsById(decisionId);
                return Optional.of(mapper.rsToDecision(rs, tags));
            }

            return Optional.empty();
        }
    }

    public List<Decision> getBy(SearchCriteria criteria) throws SQLException {
        StringBuilder queryBuilder = new StringBuilder(SqliteQueries.Search.BASE_QUERY);
        List<Object> params = new ArrayList<>();

        if (criteria.person() != null) {
            queryBuilder.append(SqliteQueries.Search.PERSON_CONDITION);
            params.add("%" + criteria.person() + "%");
        }

        if (criteria.importanceLevel() != null) {
            queryBuilder.append(SqliteQueries.Search.IMPORTANCE_CONDITION);
            params.add(criteria.importanceLevel().name());
        }

        if (criteria.date() != null) {
            if (criteria.date().from() != null) {
                queryBuilder.append(SqliteQueries.Search.DATE_FROM_CONDITION);
                params.add(criteria.date().from().format(dateFormatter));
            }
            if (criteria.date().to() != null) {
                queryBuilder.append(SqliteQueries.Search.DATE_TO_CONDITION);
                params.add(criteria.date().to().format(dateFormatter));
            }
        }

        if (criteria.tags() != null && !criteria.tags().isEmpty()) {
            String placeholders = String.join(",", Collections.nCopies(criteria.tags().size(), "?"));
            queryBuilder.append(String.format(SqliteQueries.Search.TAGS_CONDITION, placeholders));
            params.addAll(criteria.tags());
            params.add(criteria.tags().size());
        }

        queryBuilder.append(SqliteQueries.Search.ORDER_BY);

        List<Decision> decisions = new ArrayList<>();
        try (PreparedStatement ps = connection.prepareStatement(queryBuilder.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Long id = rs.getLong("id");
                Set<String> tags = getTagsById(id);
                decisions.add(mapper.rsToDecision(rs, tags));
            }
        }

        return decisions;
    }

    private Set<String> getTagsById(Long decision_id) throws SQLException {
        Set<String> tags = new HashSet<>();
        try (PreparedStatement ps = connection.prepareStatement(SqliteQueries.Tags.SELECT_BY_ID)){
            ps.setLong(1, decision_id);
            ResultSet rs = ps.executeQuery();

            while (rs.next()){
                tags.add(rs.getString("tag"));
            }
        }
        return tags;
    }


}
