package at.kacharino.springapp.controller;

import at.kacharino.springapp.service.InvoiceService;
import lombok.AllArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

import static at.kacharino.springapp.config.RabbitMQConfig.DISPATCHER_QUEUE;

@RestController
@AllArgsConstructor
@RequestMapping("/invoices")
public class InvoiceController {

    private final RabbitTemplate rabbitTemplate;
    private final InvoiceService invoiceService;

    @PostMapping("/{customerId}")
    public ResponseEntity<String> startInvoiceJob(@PathVariable("customerId") String customerId) {
        rabbitTemplate.convertAndSend(DISPATCHER_QUEUE, customerId);
        return ResponseEntity.ok("Invoice generation started for customer " + customerId);
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<?> getInvoice(@PathVariable("customerId") String customerId) {
        return invoiceService.getInvoiceByCustomerId(customerId);
    }
}