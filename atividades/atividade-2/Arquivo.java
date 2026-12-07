import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

// cria a classe para armazenar as informações dos arquivos origem e saida;

public class Arquivo {
    // declara as constantes
    private static final String HEADER_ENTRADA = "codigo;estoque;produto;preco_custo;categoria";
    private static final String HEADER_SAIDA = "codigo;nome_produto;preco_venda";

    // declara os atributos
    private BufferedWriter writer;
    private BufferedReader reader;
    private String nomeArquivo;
    private String linha;
    private String tipo;

    // ## getters e setters
    public BufferedWriter getWriter() {
        return writer;
    }

    public BufferedReader getReader() {
        return reader;
    }

    // abre pra leitura/escrita
    public void setReader(String nomeArquivo) throws Exception {
        this.reader = new BufferedReader(new FileReader(nomeArquivo));
    }

    public void setWriter(String nomeArquivo, boolean tipoEscrita) throws Exception {

        if (tipoEscrita)
            this.writer = new BufferedWriter(new FileWriter(nomeArquivo, tipoEscrita));
        else
            this.writer = new BufferedWriter(new FileWriter(nomeArquivo, false));

    }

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

    // ## construtor
    public Arquivo(String nomeArquivo, String tipo) throws Exception {
        this.nomeArquivo = nomeArquivo;
        this.tipo = tipo;
    }

    // ## MÉTODOS
    // verifica o header e valida o arquivo de acordo com o tipo

    public Boolean tipoValido(String arqComp) throws Exception {
        String linhaArqComp = "";

        // 1° cria o arquivo se não existir pra não lançar Exception, se o arquivo já
        // existir abre no modo leitura;
        criarArquivo(arqComp);
        this.setReader(arqComp);
        linhaArqComp = this.getReader().readLine();
        this.getReader().close();

        // se este objeto é do modo e a primeira linha é...
        if (linhaArqComp == null) {
        } else if (this.tipo.equals("saída")
                && linhaArqComp.equals(HEADER_SAIDA)) {

        } else if (this.tipo.equals("entrada")
                && linhaArqComp.equals(HEADER_ENTRADA)) {

        } else {
            return false;
        }

        return true;
    }

    // cria arquivo e header
    public void criarArquivo(String nomeArq) throws Exception {

        /* Cria o arquivo com o nome já informado caso não exista */
        this.setWriter(nomeArq, true);
        this.getWriter().write("");
        this.getWriter().close();

    }

    public void inserirHeader() throws Exception {
        /*
         * // abre o leitor, lê a primeira linha se for null cria o header dependendo do
         * // tipo do arquivo (entrada/saída)
         */
        this.setReader(this.nomeArquivo);
        this.setLinha(this.getReader().readLine());
        this.getReader().close();

        if (this.getLinha() == null) {
            this.setWriter(this.nomeArquivo, false);

            if (this.tipo.equals("saída")) {
                this.getWriter().write(HEADER_SAIDA);
            } else if (this.tipo.equals("entrada")) {
                this.getWriter().write(HEADER_ENTRADA);
            }

            this.getWriter().close();

        }
    }

    // verifica o nome do arquivo inserido pelo usuário, se ele não colocar extensão
    // ou se colocar atualiza para .csv
    public String atualizaNomeArq(String nomeArquivo) throws Exception {
        String nomeQuebrado[] = nomeArquivo.split("\\.");

        if (nomeQuebrado[0].contains(" ")) {
            nomeArquivo = "preco_custo.csv";
            return nomeArquivo;
        }

        if ((nomeQuebrado.length == 1) || (!nomeQuebrado[1].equalsIgnoreCase("csv"))) {
            nomeArquivo = nomeQuebrado[0] + ".csv";
        }

        return nomeArquivo;
    }

}
