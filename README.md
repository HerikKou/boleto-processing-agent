# Boleto Automation Agent

Agente desenvolvido em **Java e Spring Boot** para automatizar a consulta e obtenção da segunda via de boletos através de um portal web.

O agente utiliza **Playwright conectado ao Microsoft Edge via Chrome DevTools Protocol (CDP)** para navegar pelo portal, acessar a área financeira e obter a segunda via do boleto.

## Arquitetura

O fluxo principal do projeto é:

<img width="1267" height="645" alt="Agente de Boleto" src="https://github.com/user-attachments/assets/322b0618-2244-40cf-82a0-059dacc87c88" />


### Diagrama

![Arquitetura do projeto](docs/architecture.png)

## Fluxo da aplicação

### 1. Agent

O agente inicia o processo de automação e estabelece a conexão com o navegador.

### 2. Portal do Aluno

O agente acessa o portal utilizando uma sessão do navegador já autenticada.

A automação do login não faz parte do objetivo do projeto. A autenticação é realizada previamente no navegador.

### 3. Financeiro

Após acessar o portal, o agente navega até a área financeira.

### 4. 2ª via do boleto

Na área financeira, o agente localiza a opção para obtenção da segunda via do boleto.

### 5. Boleto

O boleto é disponibilizado para o agente, permitindo que o documento seja obtido e posteriormente processado pela aplicação.

## Tecnologias

- **Java**
- **Spring Boot**
- **Spring Batch**
- **Playwright**
- **Chrome DevTools Protocol (CDP)**
- **Apache PDFBox**
- **PostgreSQL**
- **Microsoft Edge**

## Integração com o navegador

O projeto utiliza o **Chrome DevTools Protocol (CDP)** para conectar o Playwright a uma instância do Microsoft Edge que já está em execução.

Esse modelo permite que o agente utilize uma sessão previamente autenticada no navegador, evitando que a aplicação precise reproduzir o processo de autenticação.

<img width="1026" height="631" alt="image" src="https://github.com/user-attachments/assets/7aad7863-1d5a-4a17-aac0-4354ea5f262c" />
`

## Processamento do boleto

Após a obtenção do boleto, o documento pode ser processado pela aplicação utilizando o **Apache PDFBox**.

O PDF pode ser convertido em texto para permitir a identificação das informações necessárias do documento.

Entre as informações trabalhadas pelo projeto estão:

- Valor
- Vencimento
- Informações de identificação do boleto

## Persistência

As informações obtidas durante o processamento são persistidas utilizando **PostgreSQL**.

O acesso aos dados é realizado através da camada de persistência da aplicação.

## Spring Batch

O projeto utiliza **Spring Batch** para estruturar a execução do processamento como um fluxo batch.

A utilização do Spring Batch permite organizar o processo de execução do agente e preparar a aplicação para futuras evoluções relacionadas ao processamento e tratamento das etapas.

## Execução

Para executar o projeto, é necessário possuir:

- JDK instalado
- Maven
- Microsoft Edge
- PostgreSQL
- Uma sessão autenticada no portal

O Edge deve estar disponível para conexão através do **CDP** antes da execução do agente.


## Objetivo do projeto

O projeto foi desenvolvido como uma aplicação prática de **automação de navegador integrada a um backend Java**, explorando a comunicação entre:

<img width="1141" height="883" alt="image" src="https://github.com/user-attachments/assets/c4600252-09b5-4c6a-ab33-0b00a0614bb9" />


Além da automação, o projeto envolve conceitos de:

- Automação de navegador
- Chrome DevTools Protocol
- Processamento de documentos PDF
- Extração de texto
- Processamento batch
- Persistência de dados
- Integração entre diferentes componentes

## Status

🚧 **Em desenvolvimento**

O projeto continua em evolução, principalmente nas etapas relacionadas ao processamento do boleto, validações e tratamento de possíveis falhas durante a automação.
