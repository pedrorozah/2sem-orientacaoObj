import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Transportadora implements ImportacaoArquivos {

    private static final String HEADER_CONF = "Tipo Encomenda;Sigla Tipo;Preco kg";
    private static final String HEADER_DADOS = "Nro pedido;Data postagem;Tipo encomenda;Prazo Entrega;Peso;Fone Contato";
    private static final int QTD_MAX = 10;

    private EncomendaNormal[] encomendasNormais = new EncomendaNormal[QTD_MAX];
    private EncomendaExpressa[] encomendasExpressas = new EncomendaExpressa[QTD_MAX];
    private Arquivo arquivoConf;
    private Arquivo arquivoDados;
    private int posUltimaEncomendaN = 0;
    private int posUltimaEncomendaE = 0;
    private BufferedReader reader;
    private Config dadosConfig;

    // métodos
    public boolean carregarConfiguracoes(String nomeArqConf) throws Exception {
        this.setArquivoConf(nomeArqConf);
        if (arquivoExisteCompativel(arquivoConf)) {

            // flags de encomendas normais e expressas
            boolean encontrouNormal = false;
            boolean encontrouExpressa = false;

            this.setReader(nomeArqConf);
            this.getReader().readLine();
            arquivoConf.setLinha(this.getReader().readLine());

            dadosConfig = new Config();

            while (arquivoConf.getLinha() != null) {

                String[] valorCampos = arquivoConf.getLinha().split(";");

                // VERIFICA O PRIMEIRO CAMPO E O SEGUNDO CAMPO, ENTÃO GUARDA NA VARIÁVEL A SIGLA
                // DAS ENCOMENDAS
                if (valorCampos[0].equals("Normal") && valorCampos[1].equals("EN")) {
                    encontrouNormal = true;

                    dadosConfig.setSiglaNormal(valorCampos[1]);

                    valorCampos[2] = substituirVirgula(valorCampos[2]);

                    dadosConfig.setPrecoKgNormal(Float.parseFloat(valorCampos[2]));

                } else if (valorCampos[0].equals("Expressa") && valorCampos[1].equals("EE")) {
                    encontrouExpressa = true;

                    dadosConfig.setSiglaExpressa(valorCampos[1]);

                    valorCampos[2] = substituirVirgula(valorCampos[2]);

                    dadosConfig.setPrecoKgExpressa(Float.parseFloat(valorCampos[2]));
                }

                if (encontrouNormal && encontrouExpressa) {
                    break;
                }

                arquivoConf.setLinha(this.getReader().readLine());
            }

            this.getReader().close();

            // retorna true se encontou normal e expressa.
            return encontrouNormal && encontrouExpressa;
        }

        return false;

    }

    // função que importa os dados do arquivo de dados e insere no vetor de
    // encomendas respectivo
    public int importarDados(String nomeArqDados) throws Exception {
        boolean permitidoEncNormal = true;
        boolean permitidoEncExpressa = true;
        this.setArquivoDados(nomeArqDados);

        // verifica se o arquivo existe e se é compatível, e verifica se é possível
        // inserir em algum vetor.
        if (!arquivoExisteCompativel(arquivoDados)) {
            return 0;
        }

        if (!verificaVetores(permitidoEncNormal, permitidoEncExpressa)) {
            return 2;
        }

        // abre o arquivo de dados e insere as encomendas nos seus respectivos objetos.
        this.setReader(nomeArqDados);
        this.getReader().readLine();
        arquivoDados.setLinha(this.getReader().readLine());
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate data;
        float pesoFormatado;

        // percorre o arquivo e armazena informações dos campos no vetor de strings
        while (arquivoDados.getLinha() != null && verificaVetores(permitidoEncNormal, permitidoEncExpressa)) {

            // atribui true ou false as flags dos vetores
            permitidoEncNormal = posUltimaEncomendaN < QTD_MAX;
            permitidoEncExpressa = posUltimaEncomendaE < QTD_MAX;

            // INSERE NO VETOR CORRESPONDENTE;
            String[] valorCampos = arquivoDados.getLinha().split(";");

            // se a encomenda da sigla de encomenda NORMAL e flag true
            if (valorCampos[2].equals(dadosConfig.getSiglaNormal()) && permitidoEncNormal) {
                encomendasNormais[posUltimaEncomendaN] = new EncomendaNormal();

                encomendasNormais[posUltimaEncomendaN].setNrPedido(valorCampos[0]);

                data = LocalDate.parse(valorCampos[1], formato);
                encomendasNormais[posUltimaEncomendaN].setDataPostagem(data);

                pesoFormatado = Float.parseFloat(substituirVirgula(valorCampos[4]));
                encomendasNormais[posUltimaEncomendaN].setPeso(pesoFormatado);

                posUltimaEncomendaN++;

            } else if (valorCampos[2].equals(dadosConfig.getSiglaExpressa()) && permitidoEncExpressa) {
                encomendasExpressas[posUltimaEncomendaE] = new EncomendaExpressa();

                encomendasExpressas[posUltimaEncomendaE].setNrPedido(valorCampos[0]);

                data = LocalDate.parse(valorCampos[1], formato);
                encomendasExpressas[posUltimaEncomendaE].setDataPostagem(data);

                pesoFormatado = Float.parseFloat(substituirVirgula(valorCampos[4]));
                encomendasExpressas[posUltimaEncomendaE].setPeso(pesoFormatado);

                encomendasExpressas[posUltimaEncomendaE].setPrazoEntrega(Integer.parseInt(valorCampos[3]));

                encomendasExpressas[posUltimaEncomendaE].setTelefoneRecebedor(valorCampos[5]);

                posUltimaEncomendaE++;
            }

            arquivoDados.setLinha(reader.readLine());
            // ANTES da PRÓXIMA iteração a função verifica se há vetor com espaço disponível
        }

        this.getReader().close();

        // atualiza a flag depois da última iteração
        permitidoEncNormal = posUltimaEncomendaN < QTD_MAX;
        permitidoEncExpressa = posUltimaEncomendaE < QTD_MAX;

        // verifica os status da flag para avisar na Sistema
        if (!permitidoEncExpressa && !permitidoEncNormal) {
            return 5;
        } else if (!permitidoEncNormal) {
            return 4;
        } else if (!permitidoEncExpressa) {
            return 3;
        }

        return 1;

    }

    // função que verifica se o arquivo informado é compátivel com o tipo
    public boolean arquivoExisteCompativel(Arquivo arquivo) throws Exception {

        // verifica se o arquivo existe no diretório
        if (!new File(arquivo.getNomeArquivo()).isFile()) {
            return false;
        }

        this.setReader(arquivo.getNomeArquivo());
        String headerArq = this.getReader().readLine();
        this.getReader().close();

        // se o arquivo não tiver header
        if (headerArq == null) {
            return false;
        }

        if (arquivo.getTipo().equals("conf") && HEADER_CONF.equals(headerArq)) {
            return true;
        } else if (arquivo.getTipo().equals("dados") && HEADER_DADOS.equals(headerArq)) {
            return true;
        }

        return false;
    }

    // função chamada para substituir virgula por ".", quando houver.
    public String substituirVirgula(String string) {
        if (string.contains(",")) {
            string = string.replace(",", ".");
        }

        return string;
    }

    // função que verifica a quantidade de encomendas e que permite inserir nos
    // vetores;
    public boolean verificaVetores(boolean flagNormal, boolean flagExpress) {

        if (posUltimaEncomendaN >= QTD_MAX) {
            flagNormal = false;
        }

        if (posUltimaEncomendaE >= QTD_MAX) {
            flagExpress = false;
        }

        return flagNormal || flagExpress;
    }

    // getters e setters
    public BufferedReader getReader() {
        return reader;
    }

    public void setReader(String nomeArquivo) throws Exception {
        this.reader = new BufferedReader(new FileReader(nomeArquivo));
    }

    public Arquivo getArquivoConf() {
        return arquivoConf;
    }

    public void setArquivoConf(String nome) {
        this.arquivoConf = new Arquivo(nome, "conf");
    }

    public Arquivo getArquivoDados() {
        return arquivoDados;
    }

    public void setArquivoDados(String nome) {
        this.arquivoDados = new Arquivo(nome, "dados");
    }

    public int getPosUltimaEncomendaN() {
        return posUltimaEncomendaN;
    }

    public int getPosUltimaEncomendaE() {
        return posUltimaEncomendaE;
    }

    public EncomendaNormal getEncomendasNormais(int indice) {
        return encomendasNormais[indice];
    }

    public EncomendaExpressa getEncomendasExpressas(int indice) {
        return encomendasExpressas[indice];
    }

    public Config getConfig() {
        return dadosConfig;
    }

}
