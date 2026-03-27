package com.service.kafka;

import com.service.event.CalculationCompletedEvent;
import com.service.service.impl.OfferServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class KafkaConsumerService {

    private final OfferServiceImpl offerServiceImpl;

    @KafkaListener(
            topics = "calculation-completed",
            groupId = "offer-service-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void handleCalculationCompleted(@Payload CalculationCompletedEvent event, Acknowledgment acknowledgment) {
        try {
            log.info("Received calculation completed event for candidate: {}", event.getCandidateId());
            log.info("Recommended salary: {}", event.getRecommendedSalary());
            log.info("Coefficients: {}", event.getCoefficients());

            offerServiceImpl.saveOffer(event);

            log.info("Successfully processed and saved offer for candidate: {}", event.getCandidateId());

            acknowledgment.acknowledge();

        } catch (Exception e) {
            log.error("Error processing calculation completed event for candidate: {}", event.getCandidateId(), e);
            acknowledgment.acknowledge();
        }
    }
}