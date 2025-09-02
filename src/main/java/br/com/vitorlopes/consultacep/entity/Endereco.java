package br.com.vitorlopes.consultacep.entity;

import lombok.Data;

/**
 * Representa os dados de endereço retornados pela API ViaCEP.
 * A anotação @Data do Lombok cria automaticamente os getters, setters, toString, etc.
 */
@Data
public class Endereco {
    private String cep;
    private String logradouro;
    private String complemento;
    private String bairro;
    private String localidade;
    private String uf;
    private String ibge;
    private String gia;
    private String ddd;
    private String siafi;
}

