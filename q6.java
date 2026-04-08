import java.util.Scanner;

public class CalculoCompra {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        // 1. Leitura da taxa de serviço
        System.out.print("Digite a porcentagem da taxa de serviço (ex: 10): ");
        double taxa = leitor.nextDouble();

        // 2. Leitura do Produto 1
        System.out.print("Digite o código do produto 1: ");
        int cod1 = leitor.nextInt();
        System.out.print("Digite o valor unitário do produto 1: ");
        double valor1 = leitor.nextDouble();
        System.out.print("Digite a quantidade comprada do produto 1: ");
        int quant1 = leitor.nextInt();

        // 3. Leitura do Produto 2
        System.out.print("Digite o código do produto 2: ");
        int cod2 = leitor.nextInt();
        System.out.print("Digite o valor unitário do produto 2: ");
        double valor2 = leitor.nextDouble();
        System.out.print("Digite a quantidade comprada do produto 2: ");
        int quant2 = leitor.nextInt();

        // Cálculo utilizando a fórmula fornecida
        double total = (valor1 * quant1 + valor2 * quant2) * (taxa / 100 + 1);

        // Exibição do resultado formatado
        System.out.printf("\nValor total da compra com taxa: R$ %.2f%n", total);

        leitor.close();
    }
}