package repository.sqlite;

public final class SqliteQueries {
    public static final class Schema {
        public static final String CREATE_DECISIONS_TABLE = """
            CREATE TABLE IF NOT EXISTS decisions (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                date TEXT NOT NULL,
                person TEXT NOT NULL,
                importance_level TEXT NOT NULL,
                description TEXT NOT NULL
            )
        """;

        public static final String CREATE_TAGS_TABLE = """
            CREATE TABLE IF NOT EXISTS decision_tags (
                decision_id INTEGER NOT NULL,
                tag TEXT NOT NULL,
                PRIMARY KEY (decision_id, tag),
                FOREIGN KEY (decision_id)
                REFERENCES decisions(id)
                ON DELETE CASCADE
            )
          """;
    }

    public static final class Decisions {
        public static final String INSERT = """
            INSERT INTO decisions(date, person, importance_level, description)
            VALUES(?, ?, ?, ?)
        """;

        public static final String SELECT_ALL = """
            SELECT * FROM decisions
            ORDER BY date ASC
        """;

        public static final String SELECT_BY_ID = """
            SELECT * FROM decisions
            WHERE id = ?
        """;
        public static final String DELETE = """
            DELETE FROM decisions
            WHERE id = ?
        """;
    }

    public static final class Tags {
        public static final String INSERT = """
            INSERT INTO decision_tags(decision_id, tag)
            VALUES(?, ?)
        """;

        public static final String SELECT_BY_ID = """
            SELECT * FROM decision_tags
            WHERE decision_id = ?
        """;
    }

    public static final class Search {
        public static final String BASE_QUERY = """
            SELECT DISTINCT d.*
            FROM decisions d
            LEFT JOIN decision_tags dt ON d.id = dt.decision_id
            WHERE 1=1
        """;

        public static final String PERSON_CONDITION = """
            AND d.person LIKE ?
        """;

        public static final String IMPORTANCE_CONDITION = """
            AND d.importance_level = ?
        """;

        public static final String DATE_FROM_CONDITION = """
            AND d.date >= ?
        """;

        public static final String DATE_TO_CONDITION = """
            AND d.date <= ?
        """;

        public static final String TAGS_CONDITION = """
            AND d.id IN (
                SELECT decision_id
                FROM decision_tags
                WHERE tag IN (%s)
                GROUP BY decision_id
                HAVING COUNT(DISTINCT tag) = ?
            )
        """;

        public static final String ORDER_BY = """
            ORDER BY date ASC
        """;
    }
}
