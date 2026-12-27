package br.com.freitasdev.cep_enrichment_api.repository;

import br.com.freitasdev.cep_enrichment_api.model.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EnderecoRepository extends JpaRepository<Endereco, Long> {
    Optional<Endereco> findByCep(String cep);
}