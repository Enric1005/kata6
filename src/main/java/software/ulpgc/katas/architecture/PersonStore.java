package software.ulpgc.katas.architecture;

import java.util.List;

public interface PersonStore extends AutoCloseable{
    Person read(int id);
    List<Person> read();
    void write(Person person);
    void write(List<Person> people);
    void delete(int id);
}
