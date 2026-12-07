import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Sistema {

    public static void main(String[] args) throws Exception {
        String nomeArquivo;
        String opcao;
        BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
        Transportadora transportadora = new Transportadora();

        System.out.print("Bem vindo!\nPara começar digite o nome do arquivo de configuração: ");
        nomeArquivo = teclado.readLine();

        while (!transportadora.carregarConfiguracoes(nomeArquivo)) {
            System.out.print("\nArquivo não existe ou não reconhecido.\nInforme um arquivo compatível: ");
            nomeArquivo = teclado.readLine();
        }

        do {
            System.out.println("\n######## MENU ##########\n");
            System.out.println("1. Importar arquivos de encomendas;");
            System.out.println("2. Exibir lista de encomendas NORMAIS;");
            System.out.println("3. Exibir lista de encomendas EXPRESSAS;");
            System.out.print("\nDigite a opção: ");
            opcao = teclado.readLine();

            switch (opcao) {
                case "1":
                    int result;
                    do {
                        System.out.print("Digite o nome de arquivo de dados: ");
                        nomeArquivo = teclado.readLine();
                        result = transportadora.importarDados(nomeArquivo);

                        if (result == 0) {
                            System.out.println("Arquivo não existe ou não compatível. Informe novamente.\n");
                        }
                    } while (result == 0);

                    if (result == 1) {
                        System.out.println("\nArquivo importado com sucesso!");
                    } else if (result == 2) {
                        System.out
                                .println(
                                        "Arquivo existe, mas vetores não tem capacidade para armazenar + encomendas.\n");
                    }

                    break;
                case "2":
                    int qtdEncNormais = transportadora.getPosUltimaEncomendaN();
                    System.out.println("\n##### LISTA DE ENCOMENDAS NORMAIS #######\n");
                    for (int i = 0; i < qtdEncNormais; i++) {
                        EncomendaNormal encomenda = transportadora.getEncomendasNormais(i);
                        encomenda.mostrarInfoEncomenda(transportadora.getConfig().getPrecoKgNormal());
                    }

                    break;

                case "3":
                    int qtdEncExpressas = transportadora.getPosUltimaEncomendaE();
                    System.out.println("\n##### LISTA DE ENCOMENDAS EXPRESSAS #######\n");
                    for (int i = 0; i < qtdEncExpressas; i++) {
                        EncomendaExpressa encomenda = transportadora.getEncomendasExpressas(i);
                        encomenda.mostrarInfoEncomenda(transportadora.getConfig().getPrecoKgExpressa());
                    }
                    break;

                default:
                    break;
            }

        } while (!opcao.equals("0"));

    }

}
