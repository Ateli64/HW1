import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        double r = 0;

        System.out.print("A: ");
        double a = s.nextDouble();

        System.out.print("Op (+ - * /): ");
        String op = s.next();

        System.out.print("B: ");
        double b = s.nextDouble();

        switch (op) {
            case "+":
                r = a + b;
                break;
            case "-":
                r = a - b;
                break;
            case "*":
                r = a * b;
                break;
            case "/":
                if (b != 0) {
                    r = a / b;
                } else {
                    System.out.println("Ошибка: на ноль делить нельзя! ");
                    s.close();
                    return;
                }
                break;
            default:
                System.out.println("Ошибка: неизвестная операция!");
                s.close();
                return;


        }

        System.out.println(r);
        s.close();
    }
}