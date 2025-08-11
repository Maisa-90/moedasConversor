# Conversor de Moedas em Java

Este projeto foi desenvolvido para praticar o consumo de **APIs**, a leitura de **JSON** com a biblioteca **Gson** e a manipulação de dados em **Java**. O programa, executado no console, permite converter valores entre diferentes moedas usando taxas de câmbio atualizadas em tempo real.

### Funcionalidades

O conversor suporta a conversão entre as seguintes moedas:

  * **ARS** (Peso Argentino)
  * **BOB** (Boliviano)
  * **BRL** (Real Brasileiro)
  * **CLP** (Peso Chileno)
  * **COP** (Peso Colombiano)
  * **USD** (Dólar Americano)

As taxas de câmbio são obtidas diretamente da API [ExchangeRate Host](https://exchangerate-api.com).

### Pré-requisitos

Para executar o projeto, você precisa ter instalado:

  * **Java 17** ou superior
  * Uma IDE de sua preferência (como o **IntelliJ IDEA**)

A biblioteca **Gson** (versão 2.11.0) já está incluída na pasta `lib` do projeto.

### Como Executar

1.  Clone este repositório para sua máquina local.
2.  Abra o projeto em sua IDE.
3.  No IntelliJ IDEA, verifique se o arquivo `lib/gson-2.11.0.jar` foi adicionado ao **classpath** do módulo. Caso não esteja, adicione-o nas configurações do módulo (**F4** \> **Dependencies** \> **+** \> **JARs or directories...**).
4.  Execute o arquivo `Main.java` para iniciar o programa.

### Exemplo de Uso

```bash
=== Conversor de Moedas ===
Escolhe a moeda base:
1 - ARS
2 - BOB
3 - BRL
4 - CLP
5 - COP
6 - USD
0 - Sair
Opção: 6
Escolhe a moeda para converter (target):
1 - ARS
2 - BOB
3 - BRL
4 - CLP
5 - COP
6 - USD
Opção: 3
Valor a converter (USD): 10
Resultado: 54,29 BRL (1 USD = 5,429100 BRL)
```

### Observações

  * Se a API estiver inacessível ou não responder, o programa exibirá uma mensagem de erro.
  * Este projeto foi criado com fins de aprendizado e pode ser adaptado para outras APIs ou moedas.
