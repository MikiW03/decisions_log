package repository.sqlite.mapper;

import model.Decision;
import model.ImportanceLevel;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Set;

public class SqliteDecisionMapper {
    DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public Decision rsToDecision(ResultSet rs, Set<String> tags) throws SQLException {
        return Decision.builder()
                .setId(rs.getLong("id"))
                .setDate(LocalDateTime.parse(rs.getString("date"), dateFormatter))
                .setPerson(rs.getString("person"))
                .setTags(tags)
                .setDescription(rs.getString("description"))
                .setImportanceLevel(ImportanceLevel.valueOf(rs.getString("importance_level")))
                .build();
    }
}
