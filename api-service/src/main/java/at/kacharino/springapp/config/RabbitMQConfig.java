package at.kacharino.springapp.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String DISPATCHER_QUEUE = "dispatcher-queue";

    @Bean
    public Queue dispatcherQueue() {
        return new Queue(DISPATCHER_QUEUE, false);
    }
}