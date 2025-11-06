package view;

import controller.FifaController;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;

import br.edu.fateczl.Pilha.Pilha;
import br.fatec.edu.Lista.Lista;

public class Principal {

	public static void main(String[] args) {
		FifaController opc = new FifaController();
		
		Lista<String> lista = new Lista<>();
		
		String caminho = "C:/temp";
		
		try {
			Pilha<String> pilha = new Pilha<>();
			pilha = opc.empilhaBrasileiros(caminho, "data.csv");
			
			System.out.println("Bons Brasileiros\n");
			opc.desempilhaBonsBrasileiros(pilha);

			
			System.out.println("\nLista de Jovens revelacoes\n");
			lista = opc.listaRevelacoes(caminho, "data.csv");
			
			opc.buscaListaBonsJovens(lista);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
		
	}

}
