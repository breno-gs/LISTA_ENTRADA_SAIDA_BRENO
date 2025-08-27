import java.util.Scanner;

public class Ex9 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe o raio da esfera: ");
        double raio = entrada.nextDouble();
        double area = Math.PI * Math.pow(raio, (double)2.0F);
        double perimetro = (Math.PI * 2D) * raio;
        System.out.printf("Area da esfera: %.2f\n", area);
        System.out.printf("Perimetro da esfera: %.2f", perimetro);
    }
}
