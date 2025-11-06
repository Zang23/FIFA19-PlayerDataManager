package controller;

import java.io.IOException;
import br.edu.fateczl.Pilha.Pilha;
import br.fatec.edu.Lista.Lista;

public interface IFifaController {

	public Pilha<String> empilhaBrasileiros(String caminho, String nome)throws IOException ;
	public void desempilhaBonsBrasileiros(Pilha<String> pilha)throws Exception;
	public Lista<String> listaRevelacoes(String caminhno, String nome)throws IOException, Exception;
	public void buscaListaBonsJovens(Lista<String> lista)throws IOException, Exception;

}
