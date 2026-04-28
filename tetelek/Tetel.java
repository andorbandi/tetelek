import java.util.List;

public class Tetel {
    static int[] nums = {3, 8, 2, 7, 4};
    static List<Employee> emps = List.of(
        new Employee("Áron", "Pécs", 50000),
        new Employee("Péter", "Pécs", 50000),
        new Employee("Jóskamari", "Pécs", 50000)
    );

    public static void osszegzes() {

        int sum = 0;
        for(int i=0; i<nums.length; i++) {
            sum += nums[i];
        }
        System.out.println("Az összeg: " + sum);
    }

    public static void fizetesekOsszege() {

        int sum = 0;
        for(Employee emp : emps) {
            sum += emp.salary;
        }
        System.out.println("Fizetések összege: " + sum);

    }

    public static void megszamolas() {
        int count = 0;
        for(int i=0; i<nums.length; i++) {
            if(nums[i] > 5) {
                count++;
            }
        }
        System.out.println("Darab:" + count);
    }

    public static void magasFizetes() {
        int magas = 393;
        int count = 0;
        for(Employee emp : emps) {
            if(emp.salary > magas) {
                count++;
            }
        }
        System.out.println("Magas fizetésűek száma: " + count);
    }

    public static void eldontes() {
        int ker = 5;
        int n = nums.length;
        int i = 0;
        while(i<n && nums[i] != ker) {
            i++;
        }
        if(i<n) {
            System.out.println("van: " + ker);
        }else {
            System.out.println("nincs ilyen elem: " + ker);
        }
    }

    public static void vanSzegedi() {
        String kereses = "Pécs";
        int n = emps.size();
        int i = 0;
        while(i<n && emps.get(i).city != kereses) {
            i++;
        }
        if(i<n) {
            System.out.println("van: " + kereses);
        }else {
            System.out.println("nincs ilyen elem: " + kereses);
        }
    }

    public static void kivalasztas() {
        int ker = 5;
        int n = nums.length;
        int i = 0;
        while(nums[i] != ker) {
            i++;
        }
        if(i<n) {
            System.out.println("van: " + ker);
        }else {
            System.out.println("nincs ilyen elem: " + ker);
        }
    }

}
