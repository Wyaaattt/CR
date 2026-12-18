
import java.util.*;

class Employee {

    private int empno;
    private String ename;
    private int salary;

    public Employee(int empno, String ename, int salary) {
        this.empno = empno;
        this.ename = ename;
        this.salary = salary;
    }

    public int getEmpno() {
        return empno;
    }

    public String getEname() {
        return ename;
    }

    public int getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return empno + " " + ename + " " + salary;
    }
}

public class CR {

    private static int readInt(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (s.hasNextInt()) {
                int val = s.nextInt();
                s.nextLine();
                return val;
            }
            if (!s.hasNext()) {
                return 0;
            }
            System.out.println("Invalid number.");
            s.nextLine();
        }
    }

    public static void main(String[] args) {
        List<Employee> list = new ArrayList<>();
        int c;
        try (Scanner s = new Scanner(System.in)) {
            do {
                System.out.println("1. INSERT");
                System.out.println("2. DISPLAY");
                System.out.println("0. EXIT");
                c = readInt(s, "Enter your choice: ");

                switch (c) {
                    case 1:
                        int eno = readInt(s, "Enter Empno: ");
                        System.out.print("Enter EmpName: ");
                        String ename = s.nextLine();
                        int salary = readInt(s, "Enter EmpSalary: ");

                        list.add(new Employee(eno, ename, salary));
                        break;
                    case 2:
                        if (list.isEmpty()) {
                            System.out.println("No data.");
                        } else {
                            for (Employee e : list) {
                                System.out.println(e);
                            }
                        }
                        break;
                    case 0:
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            } while (c != 0);
        }
    }
}
