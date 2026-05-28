package at.kacharino.datacollectiondispatcher.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String DISPATCHER_QUEUE = "dispatcher-queue";
    public static final String COLLECTOR_QUEUE = "collector-queue";
    public static final String RECEIVER_JOBSTART_QUEUE = "receiver-jobstart-queue";

    @Bean
    public Queue dispatcherQueue() {
        return new Queue(DISPATCHER_QUEUE, false);
    }

    @Bean
    public Queue collectorQueue() {
        return new Queue(COLLECTOR_QUEUE, false);
    }

    @Bean
    public Queue receiverJobStartQueue() {
        return new Queue(RECEIVER_JOBSTART_QUEUE, false);
    }
}