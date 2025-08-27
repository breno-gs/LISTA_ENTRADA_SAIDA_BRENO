import java.util.Scanner;

public class EX1 {
    public static void main(String[] args) {
        Scanner Entrada = new Scanner(System.in);
        System.out.println("Qual o nome do marido?");
        String NomeMarido = Entrada.nextLine();
        System.out.println("Qual o nome da esposa?");
        String NomeEsposa = Entrada.nextLine();
        System.out.println("Qual a data do casamento?");
        int DataCasamento = Entrada.nextInt();
        int AnosCasamento = 2018 - DataCasamento;
        System.out.println(NomeMarido + " é casado com " + NomeEsposa + " há " + AnosCasamento + " anos.");
    }
}