package br.com.freitasdev.cep_enrichment_api.dto;

public record ViaCepResponse(
        String cep,
        String logradouro,
        String bairro,
        String localidade,
        String uf,
        String ibge,
        Boolean erro
) {}