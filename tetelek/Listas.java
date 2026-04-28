import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Listas {
    public static void task01() {

        //Általános List interface
        // Listák létrehozása #1
        ArrayList<String> nevek = new ArrayList<>();
        // Listák létrehozása #2
        List<String> nevek2 = new ArrayList<>();

        // Listák létrehozása #3
        String[] nevTomb = new String[3];
        nevTomb[0] = "Áron";
        nevTomb[1] = "Béla";
        nevTomb[2] = "Cecil";

        // Listák létrehozása - Kezdőérték megadása
        List<String> nevek3 = new ArrayList<>(Arrays.asList(nevTomb));
        // egyszerűbb megoldás
        List<String> nevek4 = List.of("József", "Károly", "László");

        // Példa a bejárásra #1
        for(int i = 0; i < nevek4.size(); i++) {
            System.out.println(nevek4.get(i));
        }

        // Példa a bejárásra #2
        for(String nev : nevek4) {
            System.out.println(nev);
        }

        // Példa a bejárásra #3
        System.out.println("---forEach---");
        nevek4.forEach(e -> System.out.println(e));

        // Példa a bejárásra #4 - Ha csak egy utasítás van, akkor a {} elhagyható
        nevek4.forEach(e -> {System.out.println(e);});

        // Példa a bejárásra #5
        nevek4.forEach(System.out::println);

        List<Integer> numbers = List.of(3, 8, 9);
        numbers.forEach(System.out::println);

    }
}
