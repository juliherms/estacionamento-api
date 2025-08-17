### README para o Projeto Estacionamento Inteligente

# Estacionamento Inteligente

Este projeto é uma API REST desenvolvida em Java utilizando o framework Spring Boot. Ele gerencia a entrada e saída de veículos em um estacionamento.

## Tecnologias Utilizadas

- **Java**: Linguagem de programação principal.
- **Spring Boot**: Framework para criação de aplicações Java.
- **Maven**: Gerenciador de dependências e build.
- **IntelliJ IDEA**: IDE recomendada para desenvolvimento.

## Estrutura do Projeto

- `EntradaController`: Controlador responsável por gerenciar as requisições de entrada e saída de veículos.
- `EntradaService` e `SaidaService`: Serviços que contêm a lógica de negócio para entrada e saída de veículos.

## Endpoints

### Entrada de Veículo
- **URL**: `/estacionamento/entrada`
- **Método HTTP**: `POST`
- **Parâmetros**:
    - `placa` (String): Placa do veículo.
- **Resposta**:
    - `200 OK`: Confirmação de entrada do veículo.

### Saída de Veículo
- **URL**: `/estacionamento/saida`
- **Método HTTP**: `POST`
- **Parâmetros**:
    - `placa` (String): Placa do veículo.
- **Resposta**:
    - `200 OK`: Confirmação de saída do veículo.

## Como Executar o Projeto

1. Certifique-se de ter o Java 11+ e o Maven instalados.
2. Clone o repositório:
   ```bash
   git clone https://github.com/juliherms/estacionamento-inteligente.git
   ```
3. Navegue até o diretório do projeto:
   ```bash
   cd estacionamento-inteligente
   ```
4. Compile e execute o projeto:
   ```bash
   mvn spring-boot:run
   ```
5. Acesse a API em `http://localhost:8080`.

## Testes

Para executar os testes, utilize o comando:
```bash
mvn test
```

## Contribuição

1. Faça um fork do repositório.
2. Crie uma branch para sua feature:
   ```bash
   git checkout -b minha-feature
   ```
3. Faça commit das suas alterações:
   ```bash
   git commit -m "Minha nova feature"
   ```
4. Envie para o repositório remoto:
   ```bash
   git push origin minha-feature
   ```
5. Abra um Pull Request.

## Licença

Este projeto está licenciado sob a licença MIT.