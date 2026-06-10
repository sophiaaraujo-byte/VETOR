package Vetor;
import java.util.Scanner;
public class EX2 {
	public static void main(String[] args) {
		        String nomes[] = new String[5];

		        Scanner ler = new Scanner(System.in);

		        for (int i = 0; i < 5; i++) {
		            System.out.println("Informe o nome " + i + ":");
		            nomes[i] = ler.nextLine();
		        }

		        System.out.println("Nomes armazenados no vetor:");

		        for (int i = 0; i < 5; i++) {
		            System.out.println(nomes[i]);
		        }

		    }

		
	}


