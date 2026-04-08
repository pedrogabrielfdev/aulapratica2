import java.util.Scanner;
public class q4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double dinheiro,valor ;
        System.out.println("Qual o preço da gasosa: ");
        valor = scanner.nextDouble();

        System.out.println("Quanto de dinheiro tu tem: ");
        dinheiro = scanner.nextDouble();

        valor = dinheiro/valor;

        System.out.println("da pra comprar esses litros:" +  valor);

        scanner.close();

    }
}