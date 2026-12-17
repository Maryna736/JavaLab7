import java.util.Arrays;
import java.util.function.Function;
import java.util.function.Predicate;


public class Task5 {

    // Слово складається тільки з різних символів,
    // якщо кількість унікальних символів дорівнює довжині слова
    static final Predicate<String> hasOnlyDistinctChars =
            word -> word.chars().distinct().count() == word.length();

    // Розбиває рядок за пробілами та whitespace, фільтрує слова і повертає String[]
    static final Function<String, String[]> findWords =
            text -> Arrays.stream(text.trim().split("\\s+"))
                    .filter(w -> !w.isEmpty())
                    .filter(hasOnlyDistinctChars)
                    .toArray(String[]::new);

    public static void main(String[] args) {
        String text = "hello world java lambda stream code\tabcd\nloop abc aa";

        String[] result = findWords.apply(text);

        System.out.println("Вхідний рядок: " + text.replaceAll("\\s", " "));
        System.out.println("Результат: " + Arrays.toString(result));
    }
}
