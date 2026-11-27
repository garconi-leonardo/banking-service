package br.com.alura.exception;

public class AgenciaNaoAtivaOuNaoEncontradaException extends RuntimeException {

    public AgenciaNaoAtivaOuNaoEncontradaException(String cnpj) {
        super("Agência com CNPJ " + cnpj + " não está ativa ou não foi encontrada na Receita.");
    }
}
