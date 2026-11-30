package pl.uo.strumienie;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;

/**
 * Zadanie 1 – wczytanie danych.
 *
 * Najpierw zaimplementuj Order.parse (zadanie 1a), potem metodę load (zadanie 1b).
 * Od działania metody load zależą programy main w pozostałych zadaniach (testy – nie).
 */
public class Zadanie1 {

    /**
     * ZADANIE 1b. Wczytuje plik CSV za pomocą Files.lines.
     *  - pomija pierwszy wiersz (nagłówek),
     *  - pomija wiersze puste (nie liczą się jako błędne),
     *  - pozostałe wiersze zamienia na zamówienia metodą Order.parse,
     *  - zwraca listę poprawnych zamówień i liczbę wierszy odrzuconych.
     */
    public static LoadResult load(Path file) throws IOException {
        // TODO
        try (Stream<String> lines = Files.lines(file)) {
            List<String> rows = lines.skip(1).filter(line -> !line.isBlank()).toList();

            List<Order> orders = rows.stream().map(Order::parse).flatMap(Optional::stream).toList();

            return new LoadResult(orders, rows.size() - orders.size());
        }
//        throw new UnsupportedOperationException("TODO: zadanie 1b – load");
    }

    public static void main(String[] args) throws IOException {
        LoadResult result = load(DataFiles.ordersCsv());

        System.out.println("Wczytano zamówień: " + result.orders().size());
        System.out.println("Odrzucono wierszy: " + result.rejected());
        System.out.println("Pierwsze trzy zamówienia:");
        result.orders().stream().limit(3).forEach(System.out::println);
    }
}
