import java.util.Scanner;

public class Bike {

    private int productId;
    private String productName;

    static int totalProducts = 0;

    Bike(int productId, String productName) {
        this.productId = productId;
        this.productName = productName;
        totalProducts++;
    }

    void display() {
        System.out.println("Product ID : " + productId);
        System.out.println("Product Name : " + productName);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Product 1 ID:");
        int id1 = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Product 1 Name:");
        String name1 = sc.nextLine();

        Bike p1 = new Bike(id1, name1);

        System.out.println("Enter Product 2 ID:");
        int id2 = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Product 2 Name:");
        String name2 = sc.nextLine();

        Bike p2 = new Bike(id2, name2);

        p1.display();
        System.out.println();

        p2.display();

        System.out.println("\nTotal Products Created : " + totalProducts);

        sc.close();
    }
}