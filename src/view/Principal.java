package view;

import java.util.Scanner;

import controller.PalindromoController;

public class Principal {

	public static void main(String[] args) {
		
		PalindromoController pc = new PalindromoController();
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Digite uma palavra: ");
		String palavra = scan.nextLine();
		
		String aux = palavra;
		
		aux.replace(" ", "");
		
		String inv = pc.invertePalavra(aux);
		
		if (pc.comparaPalavras(palavra, inv) ) {
			System.out.println(palavra+ " é um palíndromo!");
		} else {
			System.out.println(palavra+ " não é um palíndromo!");
		}
		scan.close();
	}
}
