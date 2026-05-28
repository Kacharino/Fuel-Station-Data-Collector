package at.kacharino.datacollectionreceiver.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String RECEIVER_JOBSTART_QUEUE = "receiver-jobstart-queue";
    public static final String RECEIVER_DATA_QUEUE = "receiver-data-queue";

    @Bean
    public Queue receiverJobStartQueue() {
        return new Queue(RECEIVER_JOBSTART_QUEUE, false);
    }

    @Bean
    public Queue receiverDataQueue() {
        return new Queue(RECEIVER_DATA_QUEUE, false);
    }
}