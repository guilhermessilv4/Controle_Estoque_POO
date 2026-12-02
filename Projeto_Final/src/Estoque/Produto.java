package Estoque;

public abstract class Produto {
    private String nome;
    private int quantidade;
    private int estoqueMinimo;
    private Fornecedor fornecedor;

    public Produto(String nome, int quantidade, int estoqueMinimo, Fornecedor fornecedor) {
        this.nome = nome;
        this.quantidade = quantidade;
        this.estoqueMinimo = estoqueMinimo;
        this.fornecedor = fornecedor;
    }

    public void removerEstoque(int valor) throws EstoqueInsuficienteException {
        if (valor <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        if (valor > this.quantidade) {
            throw new EstoqueInsuficienteException(this.nome, this.quantidade, valor);
        }
        this.quantidade -= valor;
    }

    public boolean adicionarEstoque(int valor) {
        if (valor <= 0) return false;
        this.quantidade += valor;
        return true;
    }

    public boolean isEstoqueBaixo() {
        return this.quantidade <= this.estoqueMinimo; }

    public String getNome() {
        return nome; }
    public int getQuantidade() {
        return quantidade; }

    public abstract String getTipo();
}
