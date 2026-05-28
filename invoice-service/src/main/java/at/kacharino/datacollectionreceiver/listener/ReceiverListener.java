package at.kacharino.datacollectionreceiver.listener;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static at.kacharino.datacollectionreceiver.config.RabbitMQConfig.*;

@Component
public class ReceiverListener {

    private final List<String> collectedData = new ArrayList<>();
    private String currentCustomer = null;

    @RabbitListener(queues = RECEIVER_JOBSTART_QUEUE)
    public void handleJobStart(String message) {
        System.out.println("[Receiver] Job start: " + message);
        collectedData.clear();
        currentCustomer = extractCustomerId(message);
    }

    @RabbitListener(queues = RECEIVER_DATA_QUEUE)
    public void handleChargeData(String message) {
        System.out.println("[Receiver] Data: " + message);

        if (message.startsWith("END")) {
            createPdf();
            return;
        }

        collectedData.add(message);
    }

    private void createPdf() {
        if (currentCustomer == null) {
            return;
        }

        String filename = "invoice_customer_" + currentCustomer + ".pdf";
        try (FileOutputStream fos = new FileOutputStream(filename);
             PdfWriter writer = new PdfWriter(fos);
             PdfDocument pdf = new PdfDocument(writer);
             Document doc = new Document(pdf)) {

            doc.add(new Paragraph("Invoice for customer " + currentCustomer));
            doc.add(new Paragraph("Generated: " + LocalDateTime.now()));
            doc.add(new Paragraph("--------------------------------"));

            for (String line : collectedData) {
                doc.add(new Paragraph(line));
            }

            System.out.println("[Receiver] PDF created: " + filename);
            collectedData.clear();

        } catch (IOException e) {
            System.err.println("[Receiver][ERROR] Could not create PDF for customer " + currentCustomer);
            e.printStackTrace();
        }
    }

    private String extractCustomerId(String msg) {
        // "Job started for customer 2" → "2"
        if (msg == null) return "unknown";
        if (msg.contains("customer")) {
            return msg.substring(msg.lastIndexOf(" ") + 1);
        }
        return "unknown";
    }
}