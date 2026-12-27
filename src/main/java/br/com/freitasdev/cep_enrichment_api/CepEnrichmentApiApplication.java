package br.com.freitasdev.cep_enrichment_api;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
@OpenAPIDefinition(
		info = @Info(
				title = "CEP Enrichment API",
				version = "1.0",
				description = "API para consulta, enriquecimento e cache de endereços usando a ViaCEP e PostgreSQL."
		)
)
public class CepEnrichmentApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(CepEnrichmentApiApplication.class, args);
	}
}