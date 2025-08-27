import java.util.Scanner;

public class EX2 {
    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);
        System.out.println("Escreva um número:");
        double num1 = num.nextDouble();
        System.out.println("Escreva outro número:");
        double num2 = num.nextDouble();
        double quociente = num1 / num2;
        double resto = num1 % num2;
        System.out.println("Dividendo = " + num1);
        System.out.println("Divisor = " + num2);
        System.out.println("Quociente = " + quociente);
        System.out.println("Resto = " + resto);
    }
}
