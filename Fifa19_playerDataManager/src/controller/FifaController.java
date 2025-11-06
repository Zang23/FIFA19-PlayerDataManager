package controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

import br.edu.fateczl.Pilha.Pilha;
import br.fatec.edu.Lista.Lista;

public class FifaController implements IFifaController{

	@Override
	public Pilha<String> empilhaBrasileiros(String caminho, String nome) throws IOException {
		
		Pilha<String> pilha = new Pilha<>();
		
		File arquivo = new File(caminho, nome);
		
		if(arquivo.exists() && arquivo.isFile()) {
			
			FileInputStream fluxo = new FileInputStream(arquivo);
			InputStreamReader leitor = new InputStreamReader(fluxo);
			BufferedReader buffer = new BufferedReader(leitor);
			
			String linha = buffer.readLine();
			
			while(linha != null) {
				
				String[] vetPalavra = linha.split(",");
				
				if(vetPalavra[5].toLowerCase().equals("brazil")) {
					pilha.push(linha);
				}
				linha = buffer.readLine();
			}
		}else {
			System.out.println("arquivo nao encontrado");
		}
		
		return pilha;
	}

	@Override
	public void desempilhaBonsBrasileiros(Pilha<String> pilha) throws Exception {
		
		while(!pilha.isEmpty()) {
			
			String linha = pilha.pop();
			String[] vetLinha = linha.split(",");
			int overall = Integer.parseInt(vetLinha[7]);
			
			if(overall > 80) {
				System.out.println("Nome: "+vetLinha[2] + " - " + "Overall: "+overall);
			}
		}
		
	}

	@Override
	public Lista<String> listaRevelacoes(String caminho, String nome) throws IOException, Exception {
		
		Lista<String> lista = new Lista<>();
		
		File arquivo = new File(caminho, nome);
		
		if(arquivo.exists() && arquivo.isFile()) {
			
			FileInputStream fluxo = new FileInputStream(arquivo);
			InputStreamReader leitor = new InputStreamReader(fluxo);
			BufferedReader buffer = new BufferedReader(leitor);
			
			String linha =  buffer.readLine();
			
			linha = buffer.readLine();
			
			while(linha != null) {
				
				String[] vetLinha = linha.split(",");
				int idade = Integer.parseInt(vetLinha[3]);
				
				if(idade <= 20) {
					lista.addLast(linha);
				}
				
				linha = buffer.readLine();
			}
			
		}
		return lista;
	}

	@Override
	public void buscaListaBonsJovens(Lista<String> lista) throws IOException, Exception {
		
		
		while(!lista.isEmpty()) {
			
			String[] vetLinha = lista.removeFirst().split(",");
			
			int idade = Integer.parseInt(vetLinha[3]);
			int overall = Integer.parseInt(vetLinha[7]);
			
			if(idade <= 20 && overall > 80) {
				System.out.println("Nome: " + vetLinha[2] + " - " + "Idade: "+idade + " - " + "Overall: "+overall);
			}
			
		}
		
	}

}
