import java.util.Scanner;

public class Employee {

    private String employeeName;
    static int count = 0;

    Employee(String employeeName) {
        this.employeeName = employeeName;
        count++;
    }

    void display() {
        System.out.println("Employee Name : " + employeeName);
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Employee 1 Name:");
        Employee e1 = new Employee(sc.nextLine());

        System.out.println("Enter Employee 2 Name:");
        Employee e2 = new Employee(sc.nextLine());

        e1.display();
        e2.display();

        System.out.println("Total Employees : " + count);

        sc.close();
    }
}
