package pl.uo.lambdy;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Zadanie 3 – własne metody przyjmujące funkcje.
 *
 * Metody filter i map napisz zwykłą pętlą – bez Stream API.
 * Metody nie mogą modyfikować listy źródłowej; zwracają nową listę.
 */
public class Zadanie3 {

    /** Zwraca nową listę studentów, dla których predykat p zwraca true (w kolejności z src). */
    public static List<Student> filter(List<Student> src, Predicate<Student> p) {
        List<Student> result = new ArrayList<>();

        for (Student s : src) {
            if (p.test(s)) {
                result.add(s);
            }
        }

        return result;
    }

    /** Zwraca nową listę wyników funkcji f – po jednym dla każdego studenta z src. */
    public static List<String> map(List<Student> src, Function<Student, String> f) {
        // TODO
        List<String> result = new ArrayList<>();

        for (Student s : src) {
            result.add(f.apply(s));
        }

        return result;
    }

    // TODO: zdefiniuj tu trzy osobne predykaty (np. jako pola static final):
    //   - student III roku,
    //   - średnia co najmniej 4,0,
    //   - kierunek Informatyka.
    private static final Predicate<Student> THIRD_YEAR = s -> s.year() == 3;

    private static final Predicate<Student> GOOD_AVG =  s -> s.avg() >= 4.0;

    private static final Predicate<Student> IT_MAJOR = s -> "Informatyka".equals(s.major());


    /**
     * III rok, średnia co najmniej 4,0 i kierunek inny niż Informatyka.
     * Złóż wynik z trzech predykatów powyżej wyłącznie za pomocą and(...) i negate().
     * Pamiętaj, że kierunek może mieć wartość null.
     */
    public static Predicate<Student> thirdYearGoodAvgNotIt() {
        // TODO
        return THIRD_YEAR.and(GOOD_AVG).and(IT_MAJOR.negate());
    }

    public static void main(String[] args) {
        List<Student> students = StudentData.students();

        // TODO: wywołaj filter i map łącznie co najmniej cztery razy, z różnymi lambdami
        //       lub referencjami do metod, i wypisz wyniki. Na przykład:
        //       - studenci ze średnią powyżej 4,5,
        //       - same nazwiska,
        //       - „imię nazwisko” w jednym napisie,
        //       - nazwiska wielkimi literami.

        // studenci ze średnią powyżej 4,5,
        System.out.println("=== Studenci ze średnią powyżej 4,5 ===");
        filter(students, s -> s.avg() > 4.5).forEach(System.out::println);

        // same nazwiska,
        System.out.println("\n=== Nazwiska studentów ===");
        map(students, Student::lastName).forEach(System.out::println);

        // „imię nazwisko” w jednym napisie,
        System.out.println("\n=== Imię i nazwisko ===");
        map(students, s -> s.firstName() + " " + s.lastName()).forEach(System.out::println);

        // nazwiska wielkimi literami.
        System.out.println("\n=== Nazwiska wielkimi literami ===");
        map(students, s -> s.lastName().toUpperCase()).forEach(System.out::println);
    }
}
