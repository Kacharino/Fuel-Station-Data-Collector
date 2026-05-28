package at.kacharino.stationdatacollector.listener;

import at.kacharino.stationdatacollector.entity.Charge;
import at.kacharino.stationdatacollector.repository.ChargeRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

import static at.kacharino.stationdatacollector.config.RabbitMQConfig.*;

@Component
public class CollectorListener {

    private final ChargeRepository chargeRepository;
    private final RabbitTemplate rabbitTemplate;

    public CollectorListener(ChargeRepository chargeRepository, RabbitTemplate rabbitTemplate) {
        this.chargeRepository = chargeRepository;
        this.rabbitTemplate = rabbitTemplate;
    }

    @RabbitListener(queues = COLLECTOR_QUEUE)
    public void handleCustomerRequest(String customerId) {
        System.out.println("[Collector] Received request for customer " + customerId);

        List<Charge> charges = chargeRepository.findByCustomerId(Integer.parseInt(customerId));

        if (charges.isEmpty()) {
            System.out.println("[Collector] No charges found for customer " + customerId);
            return;
        }

        for (Charge c : charges) {
            String message = String.format("Customer %d - Charge %.2f kWh", c.getCustomerId(), c.getKwh());
            rabbitTemplate.convertAndSend(RECEIVER_DATA_QUEUE, message);
            System.out.println("[Collector] → sent charge data: " + message);
        }
        rabbitTemplate.convertAndSend(RECEIVER_DATA_QUEUE, "END Customer " + customerId);
        System.out.println("[Collector] → sent END signal for Customer " + customerId);
    }
}