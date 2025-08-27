import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Vamos resolver a equação: Eq = 2 * sqrt(3x+30)/ 3 + (y-32)^4");
        System.out.println("Informe um valor para X: ");
        int x = entrada.nextInt();
        System.out.println("Informe um valor para Y");
        int y = entrada.nextInt();
        double equacao = (double)2.0F * Math.sqrt((double)(3 * x + 30)) / (double)3.0F + Math.pow((double)(y - 32), (double)4.0F);
        System.out.println("Resultado da equação para os valores de X e Y sendo, respectivamente: " + x + " e " + y);
        System.out.printf("equação = %.2f", equacao);
    }
}