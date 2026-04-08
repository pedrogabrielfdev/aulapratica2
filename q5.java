import java.util.Scanner;

public class q5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double precoInteira = 40.00;

        System.out.print("Digite o tipo de ingresso (I para inteira, M para meia): ");
        char tipo = scanner.next().toUpperCase().charAt(0);

        if (tipo == 'I') {
            System.out.printf("Valor a pagar: R$ %.2f%n", precoInteira);
        } else if (tipo == 'M') {
            double valorMeia = precoInteira * 0.5;
            System.out.printf("Valor a pagar: R$ %.2f%n", valorMeia);
        } else {
            System.out.println("Tipo de ingresso inválido!");
        }

        scanner.close();
    }
}