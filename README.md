# API de Consulta de Endereço por CEP

![Java](https://img.shields.io/badge/Java-21%2B-blue.svg)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen.svg)

Uma API RESTful simples e eficiente construída com Spring Boot para consultar endereços brasileiros a partir de um CEP. O projeto demonstra a integração com APIs externas e a otimização de performance através de cache.

---

## Funcionalidades Principais

* **Consulta de CEP:** Endpoint principal que recebe um CEP e retorna o endereço completo.
* **Integração com API Externa:** Utiliza o `RestTemplate` do Spring para consumir os dados da API pública [ViaCEP](https://viacep.com.br/).
* **Cache de Performance:** Implementa o `Spring Boot Cache` para armazenar os resultados de consultas já realizadas, garantindo respostas instantâneas para requisições repetidas e reduzindo a carga sobre o serviço externo.
* **Mapeamento Automático:** Converte a resposta JSON da API externa para objetos Java de forma automática utilizando a biblioteca Jackson, integrada ao Spring.

## Tecnologias Utilizadas

* **Java 21+**
* **Spring Boot**
* **Spring Web**: Para a construção de endpoints REST.
* **Spring Boot Cache**: Para a implementação do cache de memória.
* **RestTemplate**: Para a comunicação com a API ViaCEP.
* **Maven**: Gerenciador de dependências e build do projeto.
* **Lombok**: Para reduzir o código boilerplate (getters, setters, etc.).

## Como Executar o Projeto

Siga os passos abaixo para executar a aplicação localmente.

### Pré-requisitos
* **Java JDK 21** ou superior instalado.
* **Maven** instalado e configurado no seu sistema.

### Passos
1.  **Clone o repositório:**
    ```bash
    git clone https://URL_DO_REPOSITORIO.git
    cd nome-do-projeto
    ```

2.  **Execute a aplicação:**
    Não é necessária nenhuma configuração de banco de dados, pois o projeto consome uma API externa.
    ```bash
    mvn spring-boot:run
    ```

A API estará disponível em `http://localhost:8080`.

## Como Usar a API

O endpoint principal está disponível para requisições `GET`.

**Endpoint:** `GET /enderecos/{cep}`

* **`{cep}`**: O CEP a ser consultado (somente números).

#### Exemplo de Requisição

Você pode testar diretamente no seu navegador ou usar uma ferramenta como o Postman ou `curl`.

**Usando o `curl`:**
```bash
curl http://localhost:8080/enderecos/01001000
```

**Usando o Navegador:**
Simplesmente acesse a URL:
`http://localhost:8080/enderecos/01001000`

#### Exemplo de Resposta (Sucesso)

Uma requisição bem-sucedida retornará um status `200 OK` com o seguinte corpo em JSON:

```json
{
    "cep": "01001-000",
    "logradouro": "Praça da Sé",
    "complemento": "lado ímpar",
    "bairro": "Sé",
    "localidade": "São Paulo",
    "uf": "SP",
    "ibge": "3550308",
    "gia": "1004",
    "ddd": "11",
    "siafi": "7107"
}
```

---

## Autor

Feito por **Vítor Lopes**.

[![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/vítor-hugo-lellis-lopes-5450651b3)
[![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/vhllopes)