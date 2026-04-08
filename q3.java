import java.util.Scanner;
public  class  q3 {
    public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);
    System.out.println("Qual é o valor do produto: ");
    double preco = scanner.nextDouble();
    
    System.out.println("Agora digite a quantidade comprada do produto: ");
    double quant = scanner.nextDouble();

    double total = preco * quant;

    if (total >=100) {
         double desconto = (total*0.08);
         total = total - desconto;

        System.out.println("Parabens você adquiriu um desconto de 8% aqui está o total a pagar: R$:"+ total);

    }else{
        System.out.println("Esse é o total a pagar R$:" + total);

    }

    scanner.close();
    }
}