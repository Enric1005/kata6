package software.ulpgc.katas.infrastructure.dialects;

import software.ulpgc.katas.infrastructure.SqlDialect;

public class MySqlDialect implements SqlDialect {
    private static final String CREATE_TABLE_MYSQL = """
            CREATE TABLE IF NOT EXISTS PEOPLE (
                ID INT PRIMARY KEY,
                NAME VARCHAR(255)NOT NULL,
                BIRTHDAY BIGINT
            );
            """;

    private static final String INSERT_UPDATE_RECORD_MYSQL = """
            INSERT INTO PEOPLE (ID, NAME, BIRTHDAY)
            VALUES(?,?,?)
            ON DUPLICATE KEY UPDATE
                NAME=VALUES(NAME),
                BIRTHDAY=VALUES(BIRTHDAY);
            """;

    private static final String SELECT_RECORDS_MYSQL = "SELECT ID,NAME,BIRTHDAY FROM PEOPLE";

    @Override
    public String createTable() {
        return CREATE_TABLE_MYSQL;
    }

    @Override
    public String updateRecord() {
        return INSERT_UPDATE_RECORD_MYSQL;
    }

    @Override
    public String deleteRecord(int id) {
        return "";
    }
}
