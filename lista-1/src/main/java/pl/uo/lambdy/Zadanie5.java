package pl.uo.lambdy;

import java.util.List;
import java.util.function.Predicate;

/**
 * Zadanie 5 – domknięcia (zmienne z otoczenia lambdy).
 *
 * Część 1. Dla fragmentów A, B i C ustal, czy się kompilują, i wyjaśnij dlaczego.
 *          Możesz je odkomentować, żeby sprawdzić. Odpowiedzi zapisz w ODPOWIEDZI.md.
 *
 * Część 2. W metodzie main policz, ile razy predykat goodAvg został wywołany podczas
 *          wykonania Zadanie3.filter(...). Nie zmieniaj metody filter ani samego warunku.
 *          Podpowiedź: zwykła zmienna lokalna typu int nie zadziała – dlaczego?
 */
public class Zadanie5 {

    // ── Fragment A ──────────────────────────────────────────
    // static void fragmentA() {
    //     int limit = 3;
    //     Predicate<Student> p = s -> s.year() > limit;
    //     limit = 4;
    // }

    // ── Fragment B ──────────────────────────────────────────
    // static void fragmentB() {
    //     int count = 0;
    //     StudentData.students().forEach(s -> count++);
    //     System.out.println(count);
    // }

    // ── Fragment C ──────────────────────────────────────────
    static class Stats {
        int count;

        void countAll(List<Student> list) {
            list.forEach(s -> count++);
        }
    }

    public static void main(String[] args) {
        List<Student> students = StudentData.students();
        int[] calls = {0};
        Predicate<Student> goodAvg = s -> { calls[0]++; return s.avg() >= 4.0; };

        // TODO: policz wywołania predykatu goodAvg podczas wykonania poniższej linii
        List<Student> good = Zadanie3.filter(students, goodAvg);

        System.out.println("Studenci ze średnią >= 4,0: " + good.size());
        System.out.println("Predykat wywołano " + calls[0] + " razy");
    }
}
