package mate;
import java.util.Scanner;
public class atividade {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		 
        System.out.print("Digite o primeiro número: ");
        int numero1 = sc.nextInt();
 
        System.out.print("Digite o segundo número: ");
        int numero2 = sc.nextInt();
 
        int resultado = numero1 + numero2;
 
        System.out.println("A soma é: " + resultado);
 
        sc.close();
    }
}

