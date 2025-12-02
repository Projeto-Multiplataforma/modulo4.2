package br.com.fatec.produter.event;

import br.com.fatec.produter.entity.Mensagem;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.kafka.core.KafkaTemplate;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

@Component
public class EmissorKafka {
    private final KafkaTemplate<String, Mensagem> produtorKafka;
    private final String topicoDestino;

    public EmissorKafka(
            KafkaTemplate<String, Mensagem> produtorKafka,
            @Value("${spring.kafka.topic.consumer}") String topicoDestino
    ) {
        this.produtorKafka = produtorKafka;
        this.topicoDestino = topicoDestino;
    }

    public void criar(Mensagem conteudo)
            throws ExecutionException, InterruptedException, TimeoutException {

        produtorKafka
                .send(topicoDestino, UUID.randomUUID().toString(), conteudo)
                .get(5000, TimeUnit.MILLISECONDS);
    }
}
