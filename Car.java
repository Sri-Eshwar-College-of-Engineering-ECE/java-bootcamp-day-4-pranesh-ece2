import java.util.Scanner;

public class Car {

    private String brand;
    private double price;

    static String company = "tata Motors";

    Car(String brand, double price) {
        this.brand = brand;
        this.price = price;
    }

    void display() {
        System.out.println("Company : " + company);
        System.out.println("Brand : " + brand);
        System.out.println("Price : " + price);
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Car[] cars = new Car[3];

        for (int i = 0; i < 3; i++) {
            System.out.println("Enter Brand:");
            String brand = sc.next();

            System.out.println("Enter Price:");
            double price = sc.nextDouble();

            cars[i] = new Car(brand, price);
        }

        for (Car car : cars) {
            car.display();
            System.out.println();
        }

        sc.close();
    }
}