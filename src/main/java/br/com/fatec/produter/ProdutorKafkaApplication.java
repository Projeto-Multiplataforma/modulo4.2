package br.com.fatec.produter;

import br.com.fatec.produter.event.EmissorKafka;
import br.com.fatec.produter.entity.Mensagem;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;

@SpringBootApplication
public class ProdutorKafkaApplication implements CommandLineRunner {
    private final EmissorKafka produtor;

    public ProdutorKafkaApplication(EmissorKafka produtor) {
        this.produtor = produtor;
    }

    public static void main(String[] args) {
        SpringApplication.run(ProdutorKafkaApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        produtor.criar(new Mensagem("Mensagem enviada pelo Kafka produter"));
    }
}
