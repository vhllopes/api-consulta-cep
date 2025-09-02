package br.com.vitorlopes.consultacep.controller;


import br.com.vitorlopes.consultacep.entity.Endereco;
import br.com.vitorlopes.consultacep.service.CepService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/enderecos")
public class CepController {
    @Autowired
    private CepService cepService;

    /**
     * Endpoint para buscar um endereço a partir de um CEP.
     * @param cep O CEP recebido na URL.
     * @return Os dados do endereço correspondente.
     */
    @GetMapping("/{cep}")
    public Endereco getEndereco(@PathVariable String cep) {
        return cepService.consultaEndereco(cep);
    }
}
