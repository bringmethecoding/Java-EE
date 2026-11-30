package pl.uo.strumienie;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Optional;

/**
 * Zamówienie ze sklepu internetowego.
 *
 * Uwaga: dla prostoty kwota jest typu double. W prawdziwym systemie kwoty
 * przechowuje się jako BigDecimal   albo w groszach (long).
 */
public record Order(int id, String customer, String city, LocalDate date,
                    String category, double amount, OrderStatus status) {

    /** Czy zamówienie zostało anulowane. Anulowane zamówienia nie liczą się do przychodu. */
    public boolean isCancelled() {
        return status == OrderStatus.ANULOWANE;
    }

    /**
     * ZADANIE 1a. Zamienia jeden wiersz pliku CSV na zamówienie.
     g*
     * Format wiersza: id;klient;miasto;data;kategoria;kwota;status, np.
     *   1;Ewa Wiśniewska;Poznań;2025-01-01;Elektronika;9235,29;ZREALIZOWANE
     *
     * Wiersz jest poprawny, gdy:
     *  - ma dokładnie 7 pól oddzielonych średnikiem,
     *  - id jest liczbą całkowitą,
     *  - klient, miasto i kategoria nie są puste (po obcięciu spacji),
     *  - data jest poprawną datą w formacie rrrr-mm-dd,
     *  - kwota jest liczbą z przecinkiem dziesiętnym i jest większa od zera,
     *  - status jest dokładnie jedną z nazw z OrderStatus (wielkimi literami).
     *
     * @return zamówienie albo Optional.empty() dla wiersza niepoprawnego – metoda nigdy nie rzuca wyjątku
     */
    public static Optional<Order> parse(String line) {
        // TODO
        if (line == null) {
            return Optional.empty();
        }

        String[] f = line.split(";", -1);
        if (f.length != 7) {
            return Optional.empty();
        }

        String customer = f[1].trim();
        String city = f[2].trim();
        String category = f[4].trim();
        String amountText = f[5].trim();
        if (customer.isEmpty() || city.isEmpty() || category.isEmpty() || !amountText.contains(",")) {
            return Optional.empty();
        }

        try {
            int id = Integer.parseInt(f[0].trim());
            LocalDate date = LocalDate.parse(f[3].trim());
            double amount = Double.parseDouble(amountText.replace(',', '.'));
            if (amount <= 0) {
                return Optional.empty();
            }
            OrderStatus status = OrderStatus.valueOf(f[6].trim());
            return Optional.of(new Order(id, customer, city, date, category, amount, status));
        } catch (DateTimeParseException | IllegalArgumentException e) {
            return Optional.empty();
        }
//        throw new UnsupportedOperationException("TODO: zadanie 1a – parse");
    }

    @Override
    public String toString() {
        return String.format("#%-4d %-20s %-9s %s  %-12s %10.2f zł  %s",
                id, customer, city, date, category, amount, status);
    }
}
