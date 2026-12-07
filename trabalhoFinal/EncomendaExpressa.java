public class EncomendaExpressa extends EncomendaNormal {

    // atributos
    private int prazoEntregaDias;
    private String telefoneRecebedor;

    // getters e setters
    public int getPrazoEntrega() {
        return prazoEntregaDias;

    }

    public void setPrazoEntrega(int prazoEntrega) {
        this.prazoEntregaDias = prazoEntrega;
    }

    public String getTelefoneRecebedor() {
        return telefoneRecebedor;
    }

    public void setTelefoneRecebedor(String telefoneRecebedor) {
        this.telefoneRecebedor = telefoneRecebedor;
    }

    // métodos
    @Override
    public float calcularValorFrete(float precoKG) {
        float frete = this.getPeso() * precoKG;
        if (prazoEntregaDias <= 2) {
            frete *= 1.25f;
        }
        return frete;
    }

}