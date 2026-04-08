import java.util.Scanner;
public  class  q1 {
    public static void main(String[] args) {
        
    Scanner scanner = new Scanner(System.in);

    System.out.println("digite um numéro: ");
    int numero = scanner.nextInt();
    scanner.close();
    System.out.println("Este é o número: " + numero +"\neste é o dobro: " +numero*2 + " \ne este é o triplo: " + numero * 3);
    }
}