import java.util.Scanner;
public  class  q2 {
    public static void main(String[] args) {
        
    Scanner scanner = new Scanner(System.in);
    System.out.println("Digite a sua idade: ");
    int idade = scanner.nextInt();
    
    if (idade >= 16){
        System.out.println("pode votar!!!");
    }else{ System.out.println("NAO PODE VOTAR");

    }

    scanner.close();
    }
}