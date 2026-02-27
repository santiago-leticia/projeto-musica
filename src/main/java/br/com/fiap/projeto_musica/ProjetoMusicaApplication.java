package br.com.fiap.projeto_musica;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@ComponentScan /*Vai escanar componentes*/
@EntityScan /*vai escanar as entidades para ver e seeparar o que nao é uma entidade*/
@EnableJpaRepositories
@SpringBootApplication
public class ProjetoMusicaApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjetoMusicaApplication.class, args);
	}

}
