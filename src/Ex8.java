import java.util.Scanner;

public class Ex8 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe o valor da variável A: ");
        int A = entrada.nextInt();
        System.out.println("Informe o valor da variável B: ");
        int B = entrada.nextInt();
        System.out.println("O novo valor de A é: " + B);
        System.out.println("O novo valor de B é: " + A);
    }
}

