package Estoque;

public class EstoqueInsuficienteException extends Exception {
    public EstoqueInsuficienteException(String nomeProduto, int disponivel, int solicitado) {
        super("Estoque insuficiente para " + nomeProduto
                + ": disponível " + disponivel + ", solicitado " + solicitado + ".");
    }
}
