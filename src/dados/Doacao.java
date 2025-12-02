package dados;

public abstract class Doacao {

	private String descricao;

	private double valor;

	private int quantidade;

	private Doador doador;

	public Doador getDoador() {
		return null;
	}

	public abstract String geraResumo();

    public Doacao(String descricao, double valor, int quantidade, Doador doador) {
        this.descricao = descricao;
        this.valor = valor;
        this.quantidade = quantidade;
        this.doador = doador;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public void setDoador(Doador doador) {
        this.doador = doador;
    }

}
