package at.kacharino.stationdatacollector.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String COLLECTOR_QUEUE = "collector-queue";
    public static final String RECEIVER_DATA_QUEUE = "receiver-data-queue";

    @Bean
    public Queue collectorQueue() {
        return new Queue(COLLECTOR_QUEUE, false);
    }

    @Bean
    public Queue receiverDataQueue() {
        return new Queue(RECEIVER_DATA_QUEUE, false);
    }
}