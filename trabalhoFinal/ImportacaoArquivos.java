public interface ImportacaoArquivos {
    boolean carregarConfiguracoes(String arqConfig) throws Exception;

    int importarDados(String arqDadosEntrada) throws Exception;
}
