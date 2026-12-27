package br.com.freitasdev.cep_enrichment_api.service;

import br.com.freitasdev.cep_enrichment_api.client.ViaCepClient;
import br.com.freitasdev.cep_enrichment_api.dto.ViaCepResponse;
import br.com.freitasdev.cep_enrichment_api.model.Endereco;
import br.com.freitasdev.cep_enrichment_api.repository.EnderecoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class EnderecoService {

    private final EnderecoRepository enderecoRepository;
    private final ViaCepClient viaCepClient;

    public Endereco buscarOuConsultarCep(String cep) {
        String cepLimpo = cep.replaceAll("\\D", "");
        if (cepLimpo.length() != 8) {
            throw new IllegalArgumentException("CEP inválido. Informe 8 dígitos.");
        }

        String cepFormatado = cepLimpo.substring(0, 5) + "-" + cepLimpo.substring(5);

        return enderecoRepository.findByCep(cepFormatado)
                .orElseGet(() -> {
                    ViaCepResponse response = viaCepClient.buscarPorCep(cepLimpo);

                    if (response == null || Boolean.TRUE.equals(response.erro())) {
                        throw new IllegalArgumentException("CEP não encontrado: " + cep);
                    }

                    Endereco novoEndereco = new Endereco();
                    novoEndereco.setCep(response.cep());
                    novoEndereco.setLogradouro(response.logradouro());
                    novoEndereco.setBairro(response.bairro());
                    novoEndereco.setCidade(response.localidade());
                    novoEndereco.setUf(response.uf());
                    novoEndereco.setCodigoIbge(response.ibge());
                    novoEndereco.setConsultadoEm(LocalDateTime.now());

                    return enderecoRepository.save(novoEndereco);
                });
    }
}