package pl.uo.generyki;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Zadanie 4 – generyczne repozytorium")
class RepositoryTest {

    private Repository<Student, Long> students;

    @BeforeEach
    void setUp() {
        students = new InMemoryRepository<>();
        students.save(new Student(1L, "Anna", "Nowak", 3));
        students.save(new Student(2L, "Piotr", "Kowalski", 2));
        students.save(new Student(3L, "Ewa", "Zielińska", 3));
    }

    @Test
    @DisplayName("b, c) save, findById, count")
    void saveAndFind() {
        assertEquals(3L, students.count());
        assertEquals(Optional.of("Kowalski"), students.findById(2L).map(Student::lastName));
        assertEquals(Optional.empty(), students.findById(99L));
    }

    @Test
    @DisplayName("b) save z istniejącym id zastępuje obiekt; id null jest odrzucane")
    void saveReplacesAndRejectsNullId() {
        students.save(new Student(2L, "Piotr", "Kowalski", 3));

        assertEquals(3L, students.count(), "Zastąpienie nie dodaje nowego obiektu");
        assertEquals(Optional.of(3), students.findById(2L).map(Student::year));
        assertThrows(IllegalArgumentException.class, () -> students.save(new Student(null, "X", "Y", 1)));
    }

    @Test
    @DisplayName("c) findAll w kolejności dodania; zmiana wyniku nie zmienia repozytorium")
    void findAll() {
        List<Student> all = students.findAll();

        assertEquals(List.of("Nowak", "Kowalski", "Zielińska"), all.stream().map(Student::lastName).toList());
        try {
            all.clear();
        } catch (UnsupportedOperationException ignored) {
            // lista niemodyfikowalna – też dobrze
        }
        assertEquals(3L, students.count(), "findAll nie może zwracać wewnętrznej kolekcji repozytorium");
    }

    @Test
    @DisplayName("c) deleteById zwraca, czy obiekt istniał")
    void deleteById() {
        assertTrue(students.deleteById(1L));
        assertFalse(students.deleteById(1L));
        assertEquals(2L, students.count());
    }

    @Test
    @DisplayName("d) existsById")
    void existsById() {
        assertTrue(students.existsById(3L));
        assertFalse(students.existsById(4L));
    }

    @Test
    @DisplayName("e) findAllBy – także z warunkiem dla nadtypu")
    void findAllBy() {
        assertEquals(List.of(1L, 3L), students.findAllBy(s -> s.year() == 3).stream().map(Student::id).toList());

        Predicate<Object> mentionsAnna = o -> o.toString().contains("Anna");
        assertEquals(List.of(1L), students.findAllBy(mentionsAnna).stream().map(Student::id).toList());
    }

    @Test
    @DisplayName("ta sama klasa obsługuje inny typ i inny typ identyfikatora")
    void worksForCourses() {
        Repository<Course, String> courses = new InMemoryRepository<>();
        courses.save(new Course("JEE", "Java EE", 5));
        courses.save(new Course("SPR", "Aplikacje webowe", 6));

        assertEquals(Optional.of(6), courses.findById("SPR").map(Course::ects));
        assertTrue(courses.existsById("JEE"));
        assertEquals(2L, courses.count());
    }
}
