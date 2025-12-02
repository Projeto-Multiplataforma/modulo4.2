package br.com.fatec.produter.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;

@Configuration
public class KafkaConfig {
    @Bean
    public NewTopic definirTopico(
            @Value("${spring.kafka.topic.consumer}") String nomeDoTopico,
            @Value("${spring.kafka.partitions}") int quantidadeParticoes,
            @Value("${spring.kafka.replicas}") short quantidadeReplicas
    ) {
        return new NewTopic(nomeDoTopico, quantidadeParticoes, quantidadeReplicas);
    }
}