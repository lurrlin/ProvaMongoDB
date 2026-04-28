package viagens;

public class Reserva {
	private String cliente;
	private String pacote;
	private double valor;
	private String saida;
	private String status;
	
	public Reserva(String cliente, String pacote, double valor, String saida, String status) {
		
		this.setCliente(cliente);
		this.setPacote(pacote);
		this.setValor(valor);
		this.setSaida(saida);
		this.setStatus(status);
	}

	public String getCliente() {
		return cliente;
	}

	@Override
	public String toString() {
		return "Reserva [cliente=" + cliente + ", pacote=" + pacote + ", valor=" + valor + ", saida=" + saida
				+ ", status=" + status + "]";
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	public String getPacote() {
		return pacote;
	}

	public void setPacote(String pacote) {
		this.pacote = pacote;
	}

	public double getValor() {
		return valor;
	}

	public void setValor(double valor) {
		this.valor = valor;
	}

	public String getSaida() {
		return saida;
	}

	public void setSaida(String saida) {
		this.saida = saida;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}
