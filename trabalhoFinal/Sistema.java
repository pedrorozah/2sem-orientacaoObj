import java.io.BufferedReader;
import java.io.InputStreamReader;




public class Sistema {
    
    public static void main(String[] args) throws Exception {
        String nomeArquivo;
        String opcao;
        BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
        
        System.out.println("Bem vindo!\nPara começar digite o nome do arquivo de configuração:");

        if () {
            
        } else {

        }


        do {
            System.out.println("######## MENU ##########\n");
            System.out.println("1. Importar arquivos de encomendas;");
            System.out.println("2. Exibir lista de encomendas NORMAIS;");
            System.out.println("3. Exibir lista de encomendas EXPRESSAS;");
            opcao = teclado.readLine();

            switch (opcao) {
                case "1":
                    
                    break;
                case "2":
                    
                    break;

                case "3":

                    break;

                default:
                    break;
            }

        } while (!opcao.equals("0"));

    

    }

}
