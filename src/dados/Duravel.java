package dados;

public class Duravel extends Doacao {

	private TipoDuravel tipoDuravel;

	public TipoDuravel getTipo() {
		return null;
	}

	public String geraResumo() {
		return null;
	}

    public Duravel(String descricao, double valor, int quantidade, Doador doador, TipoDuravel tipoDuravel) {
        super(descricao, valor, quantidade, doador);
        this.tipoDuravel = tipoDuravel;
    }

    public TipoDuravel getTipoDuravel() {
        return tipoDuravel;
    }

    public void setTipoDuravel(TipoDuravel tipoDuravel) {
        this.tipoDuravel = tipoDuravel;
    }
    
}
