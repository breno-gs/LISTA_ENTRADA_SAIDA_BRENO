import java.util.Scanner;

public class EX3 {
    public static void main(String[] args) {
        Scanner id = new Scanner(System.in);
        System.out.println("Qual o seu nome?");
        String Nome = id.nextLine();
        System.out.println("Qual sua idade?");
        int Idade = id.nextInt();
        int Dias = Idade * 365;
        System.out.println(Dias + " dias vividos");
    }
}