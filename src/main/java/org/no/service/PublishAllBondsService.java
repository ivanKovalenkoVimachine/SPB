package org.no.service;

import org.no.model.Bond;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class PublishAllBondsService implements Runnable {

    private final BondService bondService;
    private final SimpMessagingTemplate simpMessagingTemplate;
    private final AtomicLong fixedRate = new AtomicLong(0L);

    public PublishAllBondsService(BondService bondService, SimpMessagingTemplate simpMessagingTemplate) {
        this.bondService = bondService;
        this.simpMessagingTemplate = simpMessagingTemplate;
    }

    @Override
    public void run() {
        while (this.getFixedRate() != 0) {
            List<Bond> bonds = bondService.getAllBonds();
            String destination = "/topic/all_bonds";
            simpMessagingTemplate.convertAndSend(destination, bonds);
            try {
                Thread.sleep(this.getFixedRate());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        if (this.getFixedRate() == 0) {
            Thread.currentThread().interrupt();
        }
    }

    public Long getFixedRate() {
        return fixedRate.get();
    }

    public void setFixedRate(Long fixedRate) {
        this.fixedRate.set(fixedRate);
    }
}
