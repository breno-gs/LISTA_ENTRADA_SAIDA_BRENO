import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("informe uma temperatura em celsius: ");
        double tempCelsius = entrada.nextDouble();
        double tempFahrenheit = tempCelsius * 1.8 + (double)32.0F;
        System.out.println("Temperatura " + tempCelsius + "°C em fahrenheit: " + tempFahrenheit);
        entrada.close();
    }
}