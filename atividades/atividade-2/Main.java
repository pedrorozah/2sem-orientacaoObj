import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    Arquivo arqEntrada;
    Arquivo arqSaida;
    BufferedReader teclado;
    Boolean flag_cadastro = false;

    public static void main(String[] args) throws Exception {
        Main m = new Main();
        m.teclado = new BufferedReader(new InputStreamReader(System.in));
        m.arqEntrada = new Arquivo(null, "entrada");
        m.arqSaida = new Arquivo(null, "saída");

        m.menu();

    }

    private void menu() throws Exception {

        String op = "-1";

        do {
            System.out.println("\n=============== MENU ================");
            // chama o menu pra definir o nome dos arquivos

            if (!flag_cadastro) {
                menuArquivo();

                System.out.println("\n## ----------------------------------------------------------------------- ##");
                System.out.println("## ARQUIVOS DEFINIDOS ##\n");
                System.out.println("- arquivo de custo: " + arqEntrada.getNomeArquivo());
                System.out.println("- arquivo de venda: " + arqSaida.getNomeArquivo());

                // cria os arquivos e insere o header correspondente
                arqEntrada.criarArquivo(arqEntrada.getNomeArquivo());
                arqEntrada.inserirHeader();

                arqSaida.criarArquivo(arqSaida.getNomeArquivo());
                arqSaida.inserirHeader();

                flag_cadastro = true;
            }

            // funcionalidades principais

            System.out.println("\n## OPÇÕES ##\n");
            System.out.println("1. Calcular margem dos produtos;");
            System.out.println("2. Gerar arquivo comprar.csv;");
            System.out.println("3. Mudar nomes dos arquivos;");
            System.out.println("0. Encerrar programa");
            System.out.print("\nDigite a opção: ");
            op = teclado.readLine();

            switch (op) {
                case "1":
                    calculaMargem();
                    break;
                case "2":
                    gerarArqCompra();
                    break;
                case "3":
                    flag_cadastro = false;
                    continue;
                case "0":
                    break;
                default:
                    System.out.println("\nValor indefinido, digite uma opção válida.");
                    break;
            }

        } while (!op.equals("0"));

        System.out.println("Encerrando programa...");
    }

    private void calculaMargem() throws Exception {
        Float margem = 0f;
        String valorCampos[];
        Produto produto = new Produto();

        System.out.println("\n## MARGEM ##\n");
        System.out.print("Informe a porcentagem da margem de lucro: ");
        margem = Float.parseFloat(teclado.readLine());

        // abre arq de custo pra leitura, pula o header, seta o atributo linha para a
        // linha
        // correspondente antes de iniciar o loop;
        arqEntrada.setReader(arqEntrada.getNomeArquivo());
        arqEntrada.getReader().readLine();
        arqEntrada.setLinha(arqEntrada.getReader().readLine());

        // guarda o header no arquivo pra escreever de novo:
        arqSaida.setReader(arqSaida.getNomeArquivo());
        String header = arqSaida.getReader().readLine();
        arqSaida.getReader().close();

        // abre arq de venda pra escrita, comportamento de sobreescrita dos produtos;
        arqSaida.setWriter(arqSaida.getNomeArquivo(), false);
        arqSaida.getWriter().write(header);
        arqSaida.getWriter().newLine();

        while (arqEntrada.getLinha() != null) {

            // armazena os campos da linha em um array de strings
            valorCampos = arqEntrada.getLinha().split(";");

            // seta o produto da vez
            produto.setCodigoProduto(valorCampos[0]);
            produto.setQtdEstoque(Integer.parseInt(valorCampos[1]));
            produto.setNomeProduto(valorCampos[2]);
            produto.setPrecoCusto(Float.parseFloat(valorCampos[3].replace(",", ".")));
            produto.setCategoria(valorCampos[4]);
            produto.setPrecoVenda(margem);

            // escreve no arquivo de venda
            arqSaida.getWriter()
                    .write(produto.getCodigoProduto() + ";" + produto.getNomeProduto() + ";" + produto.getPrecoVenda());
            arqSaida.getWriter().newLine();

            arqEntrada.setLinha(arqEntrada.getReader().readLine());
        }

        // fecha arquivos
        arqEntrada.getReader().close();
        arqSaida.getWriter().close();
    }

    private void gerarArqCompra() throws Exception {
        // Ler o arquivo de custo
        // Pegar o header do arq de custo
        // Identificar quais produtos tem estoque inferior a 10 unidades
        // Copiar a linha do produto respectivo para o comprar.csv

        arqEntrada.setReader(arqEntrada.getNomeArquivo());
        String header = arqEntrada.getReader().readLine();
        arqEntrada.setLinha(arqEntrada.getReader().readLine());

        // usa o método do Arquivo pra criar o comprar.csv caso não exista
        arqEntrada.criarArquivo("comprar.csv");

        // abre o arquivo "comprar.csv" no modo escrita, adiciona o header.
        arqSaida.setWriter("comprar.csv", false);
        arqSaida.getWriter().write(header);
        arqSaida.getWriter().newLine();

        while (arqEntrada.getLinha() != null) {
            String valorCampos[] = arqEntrada.getLinha().split(";");
            if (Integer.parseInt(valorCampos[1]) < 10) {
                arqSaida.getWriter().write(arqEntrada.getLinha());
                arqSaida.getWriter().newLine();
            }
            arqEntrada.setLinha(arqEntrada.getReader().readLine());
        }

        arqEntrada.getReader().close();
        arqSaida.getWriter().close();
    }

    private void menuArquivo() throws Exception {
        String op = "-1";
        String nomeEnt, nomeSai;

        System.out.println("1. SELEÇÃO DE ARQUIVOS");

        // Seta o nome do arquivo de entrada
        do {

            System.out.println("\n################# ARQ CUSTO ###################");
            System.out.print(
                    "\nDigite o nome do arquivo de entrada (custo): ");
            nomeEnt = teclado.readLine();

            // se nome vazio, não informado
            if (nomeEnt.equals("")) {
                System.out
                        .println(
                                "\nNome vazio, deseja proceder com o nome de arquivo de entrada como preco_custo.csv?");
                System.out.println("1. Sim");
                System.out.println("2. Não");

                System.out.print("\nDigite a opção: ");
                op = teclado.readLine();
                switch (op) {
                    case "1":
                        nomeEnt = "preco_custo.csv";
                        break;
                    case "2":
                        continue;
                    default:
                        System.out.println("\nValor indefinido, digite 1 ou 2.");
                        continue;
                }
                // se nome informado
            } else {
                // atualiza nome com .csv
                nomeEnt = arqEntrada.atualizaNomeArq(nomeEnt);

                // verificação se o arquivo informado existe e se é compatível (lê a primeira
                // linha e verifica o header);
                if (arqEntrada.tipoValido(nomeEnt)) {
                    System.out.println("Deseja proceder com o arquivo: " + nomeEnt + "?");
                    System.out.println("1. Sim");
                    System.out.println("2. Não");

                    System.out.print("\nDigite a opção: ");
                    op = teclado.readLine();

                    switch (op) {
                        case "1":
                            break;
                        case "2":
                            continue;

                        default:
                            System.out.println("\nValor indefinido, digite 1 ou 2.");
                            continue;
                    }
                } else {
                    System.out.println("\nArquivo existe e não é compatível como arquivo de entrada.");
                    continue;
                }

            }

            System.out.println("\nArquivo de custo: " + nomeEnt);
            arqEntrada.setNomeArquivo(nomeEnt);
            break;
        } while (true);

        // seta o nome do arquivo de saída
        do {

            System.out.println("\n################# ARQ VENDA ###################");
            System.out.print(
                    "\nDigite o nome do arquivo de saída (venda): ");
            nomeSai = teclado.readLine();

            // se nome vazio, não informado
            if (nomeSai.equals("")) {
                System.out
                        .println(
                                "\nNome vazio, deseja proceder com o nome de arquivo de saída como preco_venda.csv?");
                System.out.println("1. Sim");
                System.out.println("2. Não");

                System.out.print("\nDigite a opção: ");
                op = teclado.readLine();
                switch (op) {
                    case "1":
                        nomeSai = "preco_venda.csv";
                        break;
                    case "2":
                        continue;
                    default:
                        System.out.println("\nValor indefinido, digite 1 ou 2.");
                        continue;
                }
                // se nome informado
            } else {
                // atualiza nome com .csv
                nomeSai = arqSaida.atualizaNomeArq(nomeSai);
                if (arqSaida.tipoValido(nomeSai)) {
                    System.out.println("Deseja proceder com o arquivo: " + nomeSai + "?");
                    System.out.println("1. Sim");
                    System.out.println("2. Não");

                    System.out.print("\nDigite a opção: ");
                    op = teclado.readLine();

                    switch (op) {
                        case "1":
                            break;
                        case "2":
                            continue;

                        default:
                            System.out.println("\nValor indefinido, digite 1 ou 2.");
                            continue;
                    }
                } else {
                    System.out.println("\nArquivo existe e não é compatível como arquivo de saída.");
                    continue;
                }
            }

            System.out.println("\nArquivo de custo: " + nomeSai);
            arqSaida.setNomeArquivo(nomeSai);
            break;
        } while (true);
    }
}
