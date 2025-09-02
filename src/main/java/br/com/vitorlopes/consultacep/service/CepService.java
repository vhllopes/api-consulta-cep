package br.com.vitorlopes.consultacep.service;

import br.com.vitorlopes.consultacep.entity.Endereco;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CepService {

    /**
     * Consulta um CEP na API externa do ViaCEP.
     * @param cep O CEP a ser consultado.
     * @return Um objeto Endereco com os dados encontrados.
     */
    @Cacheable("enderecos")
    public Endereco consultaEndereco(String cep){
        // Formata a URL da API do ViaCEP com o CEP fornecido
        String url = "https://viacep.com.br/ws/" + cep + "/json/";

        // Cria uma instância do RestTemplate para fazer a chamada HTTP
        RestTemplate restTemplate = new RestTemplate();

        // Chama a URL e espera que a resposta seja convertida para a classe Endereco
        Endereco endereco = restTemplate.getForObject(url, Endereco.class);

        return endereco;
    }
}
