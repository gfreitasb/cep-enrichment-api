package br.com.freitasdev.cep_enrichment_api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "enderecos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Endereco {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 9)
    private String cep;

    private String logradouro;
    private String bairro;
    private String cidade;
    private String uf;
    private String codigoIbge;

    private LocalDateTime consultadoEm = LocalDateTime.now();
}