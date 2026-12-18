package software.ulpgc.katas.infrastructure.dialects;

import software.ulpgc.katas.infrastructure.SqlDialect;

public class SqliteDialect implements SqlDialect {
    private static final String CREATE_TABLE_SQLITE = """
            CREATE TABLE IF NOT EXISTS PEOPLE (
                ID INTEGER PRIMARY KEY,
                NAME TEXT NOT NULL,
                BIRTHDAY INTEGER
            );
            """;

    private static final String INSERT_UPDATE_RECORD_SQLITE = """
            INSERT INTO PEOPLE (ID,NAME,BIRTHDAY)
            VALUES(?,?,?)
            ON CONFLICT(ID) DO UPDATE SET
                NAME=excluded.NAME,
                BIRTHDAY=excluded.BIRTHDAY;
            """ ;

    @Override
    public String createTable() {
        return CREATE_TABLE_SQLITE;
    }

    @Override
    public String updateRecord() {
        return INSERT_UPDATE_RECORD_SQLITE;
    }

    @Override
    public String deleteRecord(int id) {
        return "";
    }
}
