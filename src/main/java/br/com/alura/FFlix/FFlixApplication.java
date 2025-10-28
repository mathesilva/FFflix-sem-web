package br.com.alura.FFlix;

import br.com.alura.FFlix.model.DadosSerie;
import br.com.alura.FFlix.service.ConsumoApi;
import br.com.alura.FFlix.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FFlixApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(FFlixApplication.class, args);
	}


    @Override
    public void run(String... args) throws Exception {
        var  consumoApi = new ConsumoApi();
        var json = consumoApi.obterDados("https://www.omdbapi.com/?t=How+I+met+Your+Mother+&Season=1&apikey=997ae8cc");
        System.out.println(json);
        ConverteDados conversor = new ConverteDados();
        DadosSerie dados = conversor.obterDados(json, DadosSerie.class);
        System.out.println(dados);
    }
}
