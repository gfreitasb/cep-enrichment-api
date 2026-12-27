package br.com.freitasdev.cep_enrichment_api.controller;

import br.com.freitasdev.cep_enrichment_api.model.Endereco;
import br.com.freitasdev.cep_enrichment_api.service.EnderecoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/enderecos")
@RequiredArgsConstructor
@Tag(name = "Endereços", description = "Endpoints para consulta e cache de endereços por CEP")
public class EnderecoController {

    private final EnderecoService enderecoService;

    @GetMapping("/{cep}")
    @Operation(
            summary = "Consultar endereço por CEP",
            description = "Busca o CEP no banco PostgreSQL; se não existir, consulta a ViaCEP, salva no banco e retorna os dados."
    )
    public ResponseEntity<Endereco> buscarPorCep(@PathVariable String cep) {
        return ResponseEntity.ok(enderecoService.buscarOuConsultarCep(cep));
    }
}