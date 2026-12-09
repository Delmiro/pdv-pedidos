# PDV — Sistema de Pedidos Assíncronos

Aplicação desktop Java Swing integrada a um backend Spring Boot. O aceite do pedido é HTTP. O processamento é assíncrono no RabbitMQ, e a tela consulta o status.

![Java 8](https://img.shields.io/badge/Java-8-007396?logo=openjdk&logoColor=white)
![Spring Boot 2.7.18](https://img.shields.io/badge/Spring%20Boot-2.7.18-6DB33F?logo=springboot&logoColor=white)
![RabbitMQ](https://img.shields.io/badge/RabbitMQ-AMQP-FF6600?logo=rabbitmq&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-build-C71A36?logo=apachemaven&logoColor=white)
![Java Swing](https://img.shields.io/badge/UI-Java%20Swing-007396)
![JUnit 5](https://img.shields.io/badge/JUnit-5-25A162?logo=junit5&logoColor=white)
![Mockito](https://img.shields.io/badge/Mockito-starter--test-C71A36)

A janela gera o UUID e envia `POST /api/pedidos`. No `202`, a linha mostra `ENVIADO, AGUARDANDO PROCESSO`.

O consumer espera de 1 a 3 segundos. O resultado é `SUCESSO` ou, em cerca de 20% dos casos, `FALHA`. Na falha, o pedido original vai para a DLQ.

A tela consulta `GET /api/pedidos/status/{id}` a cada 4 segundos e atualiza a mesma linha. O status fica em memória.

![Pedido aceito](docs/imagens/tela-aguardando.png)

![Status SUCESSO](docs/imagens/tela-sucesso.png)

```mermaid
flowchart LR
  usuario[Usuario] --> swing[JanelaPedidos]
  swing -->|POST| controller[PedidoController]
  controller --> service[PedidoService]
  service --> store[PedidoStatusStore]
  service --> publisher[PedidoPublisher]
  publisher --> entrada[fila de entrada]
  entrada --> consumer[PedidoConsumer]
  consumer --> store
  consumer --> statusPub[StatusPublisher]
  statusPub --> filasStatus[filas de sucesso e falha]
  entrada -->|rejeicao| dlq[DLQ]
  swing -->|GET a cada 4 s| controller
```

Módulos `backend` e `aplicacaodesktop`. Java 8, Spring Boot 2.7.18, RabbitMQ, Swing, Jackson 2.13.5 e JUnit 5 com Mockito no teste de `PedidoPublisher`.

Filas: `pedidos.entrada.diego`, `pedidos.entrada.diego.dlq`, `pedidos.status.sucesso.diego`, `pedidos.status.falha.diego`.

JDK 8, Maven e o RabbitMQ de `backend/src/main/resources/application.yml`. A URL da tela está em `config.properties`.

```bash
cd backend
mvn spring-boot:run
```

```bash
cd aplicacaodesktop
mvn exec:java
```
