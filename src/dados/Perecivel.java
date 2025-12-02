package dados;

public class Perecivel extends Doacao {

	private int validade;

	private TipoPerecivel tipoPerecivel;

	public TipoPerecivel getTipoPerecivel() {
		return null;
	}

	public String geraResumo() {
		return null;
	}

    public Perecivel(String descricao, double valor, int quantidade, Doador doador, int validade, TipoPerecivel tipoPerecivel) {
        super(descricao, valor, quantidade, doador);
        this.validade = validade;
        this.tipoPerecivel = tipoPerecivel;
    }

}
