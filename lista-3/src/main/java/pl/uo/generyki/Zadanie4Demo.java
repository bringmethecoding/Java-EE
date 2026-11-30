package pl.uo.generyki;

/** Zadanie 4 – program pokazujący jedno repozytorium dla dwóch różnych typów. */
public class Zadanie4Demo {

    public static void main(String[] args) {
        Repository<Student, Long> students = new InMemoryRepository<>();
        students.save(new Student(1L, "Anna", "Nowak", 3));
        students.save(new Student(2L, "Piotr", "Kowalski", 2));
        students.save(new Student(3L, "Ewa", "Zielińska", 3));

        Repository<Course, String> courses = new InMemoryRepository<>();
        courses.save(new Course("JEE", "Java EE", 5));
        courses.save(new Course("SPR", "Aplikacje webowe (Spring)", 6));

        System.out.println("Studentów: " + students.count() + ", przedmiotów: " + courses.count());
        System.out.println("Student 2: " + students.findById(2L));
        System.out.println("Przedmiot XYZ: " + courses.findById("XYZ"));
        System.out.println("Studenci III roku: " + students.findAllBy(s -> s.year() == 3));
        System.out.println("Czy istnieje JEE? " + courses.existsById("JEE"));

        students.deleteById(1L);
        System.out.println("Po usunięciu: " + students.findAll());
    }
}
