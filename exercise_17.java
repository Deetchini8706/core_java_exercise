import java.util.Scanner;

class Car {

    String make;
    String model;
    int year;

    void getDetails() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Make: ");
        make = sc.nextLine();

        System.out.print("Enter Model: ");
        model = sc.nextLine();

        System.out.print("Enter Year: ");
        year = sc.nextInt();
    }

    void displayDetails() {
        System.out.println("Make : " + make);
        System.out.println("Model : " + model);
        System.out.println("Year : " + year);
    }

    public static void main(String[] args) {

        Car c1 = new Car();

        c1.getDetails();
        c1.displayDetails();
    }
}