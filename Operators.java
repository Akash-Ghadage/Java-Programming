import java.util.Scanner;

class Operators {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a, b, sum, mul, sub;
        double div , mod;

        System.out.print("Enter first number: ");
        a = sc.nextInt();

        System.out.print("Enter second number: ");
        b = sc.nextInt();

        sum = a + b;
        sub = a - b;
        mul = a * b;
        div = (double)a / 3;
        mod = a % b;

        System.out.println("Addition = " + sum);
        System.out.println("Substraction = " + sub);
        System.out.println("Multiplication = " + mul);
        System.out.println("Division = " + div);
        System.out.println("Modulus = " + sum);
    }
}