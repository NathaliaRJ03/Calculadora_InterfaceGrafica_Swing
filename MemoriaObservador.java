package br.com.nathalia.calc.modelo;

@FunctionalInterface
public interface MemoriaObservador {
	
	public void valorAlterado (String novoValor);
	

}
