public class Arquivo {

    private String nomeArquivo;
    private String linha;
    private String tipo;

    // construtor
    public Arquivo(String nomeArquivo, String tipo) {
        this.nomeArquivo = nomeArquivo;
        this.tipo = tipo;
    }

    // getters and setter
    public String getNomeArquivo() {
        return nomeArquivo;
    }

    public void setNomeArquivo(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }

    public String getLinha() {
        return linha;
    }

    public void setLinha(String linha) {
        this.linha = linha;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

}
