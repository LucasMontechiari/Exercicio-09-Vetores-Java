package application;

import java.util.Locale;
import java.util.Scanner;

public class mais_velho {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int n,  maioridade, posicaomaior;
		
		IO.print("Quantas pessoas serão digitadas? ");
		n = sc.nextInt();
		
		String[] name = new String[n];
		int[] age = new int[n];
		
		for(int i = 0; i < n; i++) {
			System.out.printf("Dados da %da pessoa:\n", i + 1);
			IO.print("Nome: ");
			name[i] = sc.next();
			IO.print("Idade: ");
			age[i] = sc.nextInt();
		}
		
		maioridade = age[0];
		posicaomaior = 0;
		
		for(int i = 1; i<n; i++) {
			if(age[i] > maioridade) {
				 maioridade = age[i];
				 posicaomaior = i;
			}
		}
		
		 System.out.printf("PESSOA MAIS VELHA: %s\n", name[posicaomaior]);
		
		sc.close();
	}

}
