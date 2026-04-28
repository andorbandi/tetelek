import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {

    static List<Integer> nums = List.of(35, 27, 42, 33, 85);
    static List<Employee> empList = Arrays.asList(
        new Employee(1, "Áron", "Szeged", 398),
        new Employee(2, "János", "Pécs", 392),
        new Employee(3, "Gábor", "Szeged", 400)
    );

    public static void task02() {
        System.out.println("Keresés tétel:");
        int ker = 42;
        int n = nums.size();
        int i = 0;
        while(i<n && nums.get(i) != ker) {
            i++;
        };
        if(i<n) {
            System.out.println("A keresett elem indexe: " + i);
        } else {
            System.out.println("Nincs ilyen elem a listában.");
        }
    }

    public static void searchTem() {
        String ker = "Gábor";
        int n = empList.size();
        int i = 0;
        while(i<n && !empList.get(i).getName().equals(ker)) {
            i++;
        }
        if(i<n) {
            System.out.println(ker + " indexe: " + i);
        } else {
            System.out.println("Nincs ilyen elem a listában.");
        }
    }

    public static void task01() {
        System.out.println("Kiválasztás tétel:");
        int ker = 42;
        int i = 0;
        while(nums.get(i) != ker) {
            i++;
        };
        System.out.println("A keresett elem indexe: " + i);
    }

    public static void getTemIndex() {
        String ker = "Gábor";
        int i = 0;
        while(!empList.get(i).getName().equals(ker)) {
            i++;
        }
        System.out.println("Gábor indexe: " + i);
    }

    public static void task03() {
        System.out.println("Másolás tétel:");
        List<Integer> noveltSzamok = new ArrayList<>();
        nums.forEach(e -> {
            int newValue = e + 5;
            noveltSzamok.add(newValue); 
        });

        nums.forEach(System.out::println);
    }

    public static void increaseSalary() {
        System.out.println("Fizetés növelés...");
        List<Employee> noveltFizetessel = new ArrayList<>();
        empList.forEach(e -> {
            var emp = new Employee(
                e.getId(),
                e.getName(),
                e.getCity(),
                (int)(e.getSalary() * 1.1)
            );
            noveltFizetessel.add(emp);
        });
        noveltFizetessel.forEach(System.out::println);
    }

    public static void task04() {
        System.out.println("Kiválogatá tétel...");
        List<Integer> valogatott = new ArrayList<>();
        nums.forEach(e -> {
            if(e > 40) {
                valogatott.add(e);
            }
        });
        valogatott.forEach(System.out::println);
    }

    public static void szegedekKivalogatasa() {
        System.out.println("Szegediek kiválogatása...");
        List<Employee> szegediek = new ArrayList<>();
        empList.forEach(e -> {
            if(e.getCity().equals("Szeged")) {
                szegediek.add(e);
            }
        });
        szegediek.forEach(System.out::println);
    }

    public static void szetValogatas() {
        System.out.println("Széválogatás tétel...");
        List<Integer> b = new ArrayList<>();
        List<Integer> c = new ArrayList<>();
        nums.forEach(e -> {
            if(e > 40) {
                b.add(e);
            } else {
                c.add(e);
            }
        });
        System.out.println("b elemei:");
        b.forEach(System.out::println);
        System.out.println("c elemei:");
        c.forEach(System.out::println);
    }

    public static void szegedSzetValogatas() {
        System.out.println("Szegediek szétválogatása...");
        List<Employee> szeged = new ArrayList<>();
        List<Employee> egyeb = new ArrayList<>();
        empList.forEach(e -> {
            if(e.getCity().equals("Szeged")) {
                szeged.add(e);
            } else {
                egyeb.add(e);
            }
        });
        System.out.println("Szegediek elemei:");
        szeged.forEach(System.out::println);
        System.out.println("Egyéb elemei:");
        egyeb.forEach(System.out::println);
    }

    public static void task06() {
        System.out.println("Metszet tétel...");
        List<Integer> a = List.of(3, 8, 2, 4);
        List<Integer> b = List.of(5, 3, 4, 9, 15);
        List<Integer> c = new ArrayList<>();

        int n = a.size();
        int m = b.size();

        for(int i = 0; i < n; i++) {
            int j = 0;
            while(j<m && b.get(j) != a.get(i)) {
                j++;
            }
            if(j<m) {
                c.add(a.get(i));
            }
        }
        System.out.println("Az a, b és c listák elemei:");
        a.forEach(e -> System.out.print(e + " "));
        System.out.println();
        b.forEach(e -> System.out.print(e + " "));
        System.out.println();
        c.forEach(e -> System.out.print(e + " "));
        System.out.println();

    }

    public static void szegediDolgozok() {
        List<Employee> a = Arrays.asList(
            new Employee(1, "Áron", "Szeged", 398),
            new Employee(2, "János", "Pécs", 392),
            new Employee(3, "Ferenc", "Szeged", 400)
        );
        List<Employee> b = Arrays.asList(
            new Employee(1, "Julcsi", "Szeged", 392),
            new Employee(2, "Marika", "Pécs", 391),
            new Employee(3, "Ferenc", "Szeged", 393)
        );
        List<Employee> c = new ArrayList<>();

        int n = a.size();
        int m = b.size();
        for(int i = 0; i < n; i++) {
            int j = 0;
            while(j<m && !b.get(j).getName().equals(a.get(i).getName())) {
                j++;
            }
            if(j<m) {
                c.add(a.get(i));
            }
        }
        System.out.println("Szegediek:");
        c.forEach(System.out::println);

    }

}