import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Employee {
    String name;
    String city;
    int salary;

    public Employee(String name, String city, int salary) {
        this.name = name;
        this.city = city;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return name + " " + city + " " + salary;
    }

}

public class Objekt {
    public static void task01() {
        Employee[] empArray = new Employee[3];
        empArray[0] = new Employee("József", "Budapest", 50000);
        empArray[1] = new Employee("Károly", "Debrecen", 55000);
        empArray[2] = new Employee("László", "Szeged", 60000);

        List<Employee> emps1 = new ArrayList<>(Arrays.asList(empArray));


        List<Employee> emps2 = List.of(
            new Employee("József", "Budapest", 50000), 
            new Employee("Károly", "Debrecen", 55000),
            new Employee("László", "Szeged", 60000)
        );

        for(int i = 0; i < emps2.size(); i++) {
            System.out.println(emps2.get(i));
        }

        for(Employee emp : emps2) {
            System.out.println(emp);
        }

        emps2.forEach(System.out::println);
        emps2.forEach(e -> System.out.println(e));
        int kulso = 35;
        emps2.forEach(e -> {
            System.out.println(e.salary*kulso);
        });

        

        // List<Employee> employees = new ArrayList<>();
        // employees.addAll(Arrays.asList(empArray));
    }
}
