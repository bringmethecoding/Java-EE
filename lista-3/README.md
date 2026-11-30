# Lista 3 – Generyki

**Java EE (Jakarta EE) · tydzień 4 · czas pracy na zajęciach: ok. 80 minut**

**Cel:** projektowanie klas i metod generycznych, ograniczenia typów (`extends`), świadome użycie wildcardów (`? extends`, `? super`) oraz zrozumienie, czego generyki nie potrafią z powodu *type erasure*.

## Zasady

- Nie zmieniaj testów ani plików oznaczonych „Nie zmieniaj tego pliku”.
- Nie używaj surowych typów (`List` bez `<…>`) ani adnotacji `@SuppressWarnings`.
- Ostrzeżenia kompilatora (żółte znaczniki w Eclipse) przy kodzie generycznym traktuj jak błędy.

## Jak uruchamiać (Eclipse)

1. *File → Import → Maven → Existing Maven Projects* i wskaż katalog z plikiem `pom.xml`. Wymagany JDK 21.
2. **Testy:** prawy przycisk na projekcie → *Run As → JUnit Test*. Na początku wszystkie są czerwone.
3. **Program:** prawy przycisk na pliku z metodą `main` → *Run As → Java Application* (albo Ctrl+F11 w otwartym pliku).

## Zadanie 1 – para dwóch wartości (10 min)

Plik: `Pair.java`

Rekord `Pair<A, B>` przechowuje dwie wartości dowolnych typów. Zaimplementuj:

- **a)** `of(first, second)` – statyczną fabrykę pary,
- **b)** `swap()` – nową parę z zamienionymi elementami; zwróć uwagę, że wynik ma typ `Pair<B, A>`,
- **c)** `withSecond(newSecond)` – nową parę z tym samym pierwszym elementem i nowym drugim dowolnego typu `C`.

Uruchom `main` i sprawdź, jakie typy kompilator wywnioskował w każdej linii (najedź kursorem na zmienną).

## Zadanie 2 – przedział (15 min)

Plik: `Range.java`

Rekord `Range<T extends Comparable<? super T>>` opisuje przedział domknięty `[from, to]` dla dowolnego typu, który da się porównywać: liczb, dat, napisów.

- **a)** W konstruktorze kompaktowym dodaj walidację: `null` → `NullPointerException`, `from` większe od `to` → `IllegalArgumentException`. Przedział jednopunktowy jest poprawny.
- **b)** `contains(value)` – czy wartość należy do przedziału (końce należą).
- **c)** `overlaps(other)` – czy przedziały mają co najmniej jeden wspólny punkt; `[1, 5]` i `[5, 9]` – tak.

Do porównań używaj wyłącznie `compareTo`. Ten sam kod musi działać dla `Integer`, `LocalDate` i `String`.

**Eksperyment:** gdy testy będą zielone, zmień na chwilę ograniczenie na `T extends Comparable<T>` i sprawdź, które linie w `main` przestają się kompilować. Potem przywróć oryginał. Przy odbiorze listy zapytam, dlaczego tak się dzieje.

## Zadanie 3 – metody generyczne i wildcardy (20 min)

Plik: `CollectionUtils.java`

**Krok 1.** Zaimplementuj pętlą (bez Stream API) trzy metody:

- `filter(src, p)` – nowa lista elementów spełniających warunek,
- `max(src, cmp)` – największy element według komparatora, pusty `Optional` dla pustej kolekcji,
- `copy(dest, src)` – dopisuje wszystkie elementy `src` na koniec `dest`.

Testy działania tych metod powinny być zielone.

**Krok 2.** Obecne sygnatury są zbyt sztywne: na przykład do `filter` dla listy `Integer` nie da się przekazać warunku `Predicate<Number>`, choć sensownie by działał. Dodaj do sygnatur wildcardy `? extends T` i `? super T` zgodnie z zasadą **PECS**:

> **P**roducer **E**xtends, **C**onsumer **S**uper – z kolekcji, która *produkuje* elementy (czytasz z niej), pisz `? extends T`; do tej, która je *konsumuje* (zapisujesz do niej albo przekazujesz jej elementy), pisz `? super T`.

Parametr typu ma się nazywać `T`. Następnie odkomentuj w `main` blok „Krok 2” – wszystkie linie muszą się skompilować, a testy sygnatur zmienią się na zielone.

## Zadanie 4 – generyczne repozytorium (25 min)

Pliki: `Repository.java`, `InMemoryRepository.java` (oraz gotowe: `Identifiable.java`, `Student.java`, `Course.java`, `Zadanie4Demo.java`)

Interfejs `Repository<T extends Identifiable<ID>, ID>` opisuje magazyn obiektów typu `T` o identyfikatorach typu `ID`. Jedna implementacja ma obsłużyć studentów (`Long`) i przedmioty (`String`).

W klasie `InMemoryRepository`:

- **a)** dodaj pole przechowujące obiekty – mapę id → obiekt (`LinkedHashMap`, żeby zachować kolejność dodania),
- **b)** `save` – zapis; obiekt o istniejącym id zastępuje poprzedni, obiekt z id `null` → `IllegalArgumentException`,
- **c)** `findById`, `findAll`, `deleteById`, `count`; zmiana listy zwróconej przez `findAll` nie może zmienić zawartości repozytorium.

W interfejsie `Repository` zaimplementuj metody `default`:

- **d)** `existsById` – z użyciem `findById`,
- **e)** `findAllBy(condition)` – z użyciem `findAll`.

Uruchom `Zadanie4Demo`.

## Zadanie 5 – type erasure (10 min)

Plik: `Zadanie5.java`

W komentarzach są trzy fragmenty kodu, które się **nie kompilują**. Pod każdym napisz działającą wersję w przygotowanej metodzie:

- **a)** `filled(n, factory)` – lista `n` nowych obiektów, każdy z fabryki (`Supplier`),
- **b)** `toArray(list, generator)` – tablica właściwego typu, utworzona przez generator (np. `String[]::new`),
- **c)** `onlyOfType(items, type)` – elementy danego typu (także podtypów) jako `List<T>`; użyj metod `isInstance` i `cast` z klasy `Class`.

Przy odbiorze listy wyjaśnisz, dlaczego każdy z oryginalnych fragmentów nie mógł się skompilować.

## Zadanie dodatkowe – typowana szyna zdarzeń

Plik: `TypedEventBus.java`

Zaimplementuj `subscribe(Class<T> type, Consumer<? super T> handler)` oraz `publish(Object event)`, który przekazuje zdarzenie do wszystkich obsług pasującego typu (także nadtypów) w kolejności subskrypcji i zwraca liczbę wywołanych obsług. Postaraj się nie używać rzutowania `(T)` ani `@SuppressWarnings`.

## Oddanie

- Projekt w katalogu `lista-3` w Twoim repozytorium Git, wypchnięty do zdalnego repozytorium przed początkiem kolejnych zajęć.
- Wymagane: zadania 1–5 z zielonymi testami, odkomentowany blok „Krok 2” w zadaniu 3.
- Przy odbiorze listy prowadzący poprosi o wyjaśnienie wybranych fragmentów Twojego kodu.
- Zadanie dodatkowe podnosi ocenę z listy, ale nie jest wymagane.
