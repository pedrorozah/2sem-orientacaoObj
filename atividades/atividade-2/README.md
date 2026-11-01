# Atividade 2 — Gerador de preços e lista de compras

Programa Java para processar um arquivo de produtos, calcular preços de venda
com uma margem de lucro informada pelo usuário e gerar uma lista de produtos
com estoque baixo.

## Funcionalidades

- Solicita o nome do arquivo de entrada e do arquivo de saída.
- Usa `preco_custo.csv` e `preco_venda.csv` como nomes padrão quando o usuário
  não informa um nome.
- Adiciona a extensão `.csv` quando necessário.
- Lê produtos no formato:

  ```text
  codigo;estoque;produto;preco_custo;categoria
  ```

- Solicita a margem de lucro em porcentagem.
- Calcula o preço de venda com a fórmula:

  ```text
  preco_venda = preco_custo + (preco_custo * margem / 100)
  ```

- Gera um arquivo de preços com o formato:

  ```text
  codigo;nome_produto;preco_venda
  ```

- Gera `comprar.csv` contendo os produtos com estoque inferior a 10 unidades,
  preservando os campos do arquivo de entrada.

## Organização

- `Main.java`: menu, interação com o usuário e processamento dos arquivos.
- `Arquivo.java`: leitura, escrita, cabeçalhos e validação básica dos arquivos.
- `Produto.java`: modelo de produto e cálculo do preço de venda.
- `preco_custo.csv`: exemplo de arquivo de entrada.
- `preco_venda.csv`: exemplo de arquivo gerado com os preços de venda.
- `comprar.csv`: exemplo de arquivo gerado com estoque baixo.

## Requisitos

- JDK 8 ou superior.
- Terminal ou IDE com suporte à execução de programas Java.
- Um arquivo de entrada com cabeçalho e campos separados por `;`.

## Como executar

No diretório `atividade-2`, compile os arquivos:

```bash
javac *.java
```

Execute o programa:

```bash
java Main
```

No menu:

1. Informe os nomes dos arquivos ou pressione `Enter` para usar os nomes
   padrão.
2. Escolha a opção para calcular a margem e informe a porcentagem desejada.
3. Escolha a opção para gerar `comprar.csv`.
4. Use a opção de encerramento quando terminar.

## Pontos de melhoria

- Usar `BigDecimal` para valores monetários, evitando imprecisões de `float`.
- Formatar o preço de venda com duas casas decimais.
- Validar margem, estoque, preços e linhas incompletas antes de convertê-los.
- Rejeitar arquivos vazios ou sem o cabeçalho esperado; atualmente a validação
  básica pode aceitar um arquivo vazio.
- Usar `try-with-resources` para garantir o fechamento dos leitores e escritores
  mesmo quando ocorre uma exceção.
- Permitir que o nome de `comprar.csv` seja configurado pelo usuário.
- Separar a lógica de processamento da interação do menu para facilitar testes
  automatizados.
- Remover os arquivos `.class` gerados do versionamento e adicionar uma regra
  correspondente ao `.gitignore`.

## English summary

### Activity 2 — Price and purchase-list generator

This Java program reads a product CSV file, asks the user for a profit margin,
calculates selling prices, and generates a low-stock purchase list.

It supports custom input and output filenames, with
`preco_custo.csv` and `preco_venda.csv` as defaults. The input file must use
semicolon-separated fields:

```text
codigo;estoque;produto;preco_custo;categoria
```

The program generates a selling-price file containing
`codigo;nome_produto;preco_venda` and a `comprar.csv` file with products whose
stock is below 10 units.

Requirements: JDK 8 or later.

```bash
javac *.java
java Main
```
