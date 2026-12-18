package software.ulpgc.katas.infrastructure;

import software.ulpgc.katas.architecture.Person;
import software.ulpgc.katas.architecture.PersonStore;
import software.ulpgc.katas.infrastructure.dialects.MySqlDialect;
import software.ulpgc.katas.infrastructure.dialects.SqliteDialect;

import java.sql.*;
import java.time.Instant;
import java.util.List;

public class Main {
    static void main() throws Exception {
        try (
                PersonStore source = new SqlPersonStore("jdbc:sqlite:db/sqlite/people.db", new SqliteDialect());
                PersonStore target = new SqlPersonStore("jdbc:mysql://localhost:3306/people?user=" +
                        System.getenv("MYSQL_USER") + "&password=" + System.getenv("MYSQL_PASSWORD"), new MySqlDialect());
        ) {
            target.write(source.read());
            List<Person> people = target.read();
            people.forEach(System.out::println);
        }
    }
}
