import java.util.Scanner;

public class Student {

    int rollNo;
    private String name;

    Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

    void display() {
        System.out.println("Student Details");
        System.out.println("Roll No : " + rollNo);
        System.out.println("Name : " + name);
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Student 1 Roll No:");
        int r1 = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Student 1 Name:");
        String n1 = sc.nextLine();

        Student s1 = new Student(r1, n1);

        System.out.println("Enter Student 2 Roll No:");
        int r2 = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Student 2 Name:");
        String n2 = sc.nextLine();

        Student s2 = new Student(r2, n2);

        s1.display();
        System.out.println();
        s2.display();

        sc.close();
    }
}
