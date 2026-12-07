import java.time.LocalDate;

public class EncomendaNormal {
    // atributos
    private String nrPedido;
    private LocalDate dataPostagem;
    private float peso;

    public String getNrPedido() {
        return nrPedido;
    }

    public void setNrPedido(String nrPedido) {
        this.nrPedido = nrPedido;
    }

    public LocalDate getDataPostagem() {
        return dataPostagem;
    }

    public void setDataPostagem(LocalDate dataPostagem) {
        this.dataPostagem = dataPostagem;
    }

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    // métodos
    public float calcularValorFrete(float precoKG) {
        return peso * precoKG;
    }

    // exibe as informações da encomenda na tela do terminal
    public void mostrarInfoEncomenda(float precoKG) {
        System.out.println("Nro pedido: " + this.getNrPedido() + " | Peso: " + this.getPeso() + " | Valor do frete: "
                + this.calcularValorFrete(precoKG));
    }

}
