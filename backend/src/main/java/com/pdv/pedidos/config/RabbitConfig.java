package com.pdv.pedidos.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableRabbit
@EnableConfigurationProperties(FilasProperties.class)
public class RabbitConfig {

    public static final String DLX_EXCHANGE = "pedidos.dlx.diego";

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(
            ConnectionFactory connectionFactory,
            MessageConverter jsonMessageConverter) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(jsonMessageConverter);
        factory.setDefaultRequeueRejected(false);
        return factory;
    }

    @Bean
    public DirectExchange deadLetterExchange() {
        return new DirectExchange(DLX_EXCHANGE);
    }

    @Bean
    public Queue pedidosEntradaQueue(FilasProperties filas) {
        return QueueBuilder.durable(filas.getEntrada())
                .withArgument("x-dead-letter-exchange", DLX_EXCHANGE)
                .withArgument("x-dead-letter-routing-key", filas.getEntradaDlq())
                .build();
    }

    @Bean
    public Queue pedidosEntradaDlq(FilasProperties filas) {
        return QueueBuilder.durable(filas.getEntradaDlq()).build();
    }

    @Bean
    public Binding dlqBinding(Queue pedidosEntradaDlq, DirectExchange deadLetterExchange, FilasProperties filas) {
        return BindingBuilder.bind(pedidosEntradaDlq)
                .to(deadLetterExchange)
                .with(filas.getEntradaDlq());
    }

    @Bean
    public Queue statusSucessoQueue(FilasProperties filas) {
        return QueueBuilder.durable(filas.getStatusSucesso()).build();
    }

    @Bean
    public Queue statusFalhaQueue(FilasProperties filas) {
        return QueueBuilder.durable(filas.getStatusFalha()).build();
    }
}