# Kafka Producer

Kafka producer desenvolvida em **Spring Boot 3+**, envia mensagens para um tópico configurado, que devem ser consumidas por duas aplicações consumidoras diferentes.

---

## Tecnologias utilizadas

- Java 17
- Spring Boot 3+
- kafka
---


# Estrutura

## configuration/KafkaConfig
Contém a configuração responsável por criar e registrar o tópico Kafka utilizado pelo produtor.
Define quantidade de partições e réplicas via application.properties.

## entity/Mensagem
Classe que representa o modelo de dados enviado ao Kafka.
É o objeto serializado e enviado como conteúdo da mensagem.

## event/EmissorKafka
Classe que publica mensagens no tópico Kafka.
Utiliza KafkaTemplate para enviar o objeto Mensagem com uma chave gerada por UUID.

## ProdutorKafkaApplication
Classe principal que inicia a aplicação Spring Boot.