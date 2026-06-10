package Vetor;

import java.util.Scanner;

public class EX3 {
	public static void main(String[] args) {
		int a[] = new int[5];
        int soma = 0;

        Scanner ler = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {
            System.out.println("Informe um valor:");
            a[i] = ler.nextInt();

            soma = soma + a[i];
        }

        System.out.println("Soma dos valores: " + soma);

        if (soma > 30) {
            System.out.println("A soma é maior que 30.");
        }

    
	}

}
