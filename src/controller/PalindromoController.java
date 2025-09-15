package controller;

import br.com.luizalvarenga.pilha.Pilha;

public class PalindromoController {
	
	public PalindromoController() {
		super();
	}
	
	public String invertePalavra (String palavra) {
		Pilha p = new Pilha();
		
		for (int i = 0; i < palavra.length(); i++) {
			p.push(String.valueOf(palavra.charAt(i)));
		}
		
		String invertida = "";
		while (!p.isEmpty()) {
			try {
				invertida += p.pop();
			} catch (Exception e) {
				System.err.println(e.getMessage());
			}
		}
		return invertida;
	}

	public boolean comparaPalavras (String palavra, String invertida) {
		return palavra.equalsIgnoreCase(invertida);
	}
}
