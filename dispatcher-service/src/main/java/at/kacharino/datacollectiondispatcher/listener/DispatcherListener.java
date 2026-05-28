package at.kacharino.datacollectiondispatcher.listener;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import static at.kacharino.datacollectiondispatcher.config.RabbitMQConfig.*;

@Component
public class DispatcherListener {

    private final RabbitTemplate rabbitTemplate;

    public DispatcherListener(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @RabbitListener(queues = DISPATCHER_QUEUE)
    public void handleJobStart(String customerId) {
        System.out.println("[Dispatcher] Received job for customer " + customerId);

        // an Collector weiterleiten
        rabbitTemplate.convertAndSend(COLLECTOR_QUEUE, customerId);
        System.out.println("[Dispatcher] → sent to Collector");

        // an Receiver: Job gestartet
        rabbitTemplate.convertAndSend(RECEIVER_JOBSTART_QUEUE, "Job started for customer " + customerId);
        System.out.println("[Dispatcher] → sent job-start to Receiver");
    }
}