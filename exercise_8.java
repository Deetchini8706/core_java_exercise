import java.util.Scanner;

class OperatorPrecedence {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.print("Enter third number: ");
        int c = sc.nextInt();

        int result = a + b * c;

        System.out.println("Result = " + result);

        System.out.println("Multiplication happens first because of operator precedence.");
    }
}