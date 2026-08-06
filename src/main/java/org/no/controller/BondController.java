package org.no.controller;

import org.no.model.Bond;
import org.no.service.BondService;
import org.no.service.PublishAllBondsService;
import org.no.utils.SimpleBondJsonParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Logger;

@RestController
@RequestMapping("/bond")
public class BondController {

    private static final Logger LOGGER = Logger.getLogger(BondController.class.getName());
    private final BondService bondService;
    private final PublishAllBondsService publishAllBondsService;

    @Autowired
    public BondController(BondService bondService, SimpMessagingTemplate simpMessagingTemplate, PublishAllBondsService publishAllBondsService) {
        this.bondService = bondService;
        this.publishAllBondsService = publishAllBondsService;
    }

    @GetMapping("/all")
    public List<Bond> getAllBonds() {
        return bondService.getAllBonds();
    }

    @GetMapping("/{id}")
    public List<Bond> getBondById(@PathVariable String id) {
        return bondService.getBondById(id);
    }

    @MessageMapping("/bond")
    @SendTo("/topic/bonds")
    public List<Bond> getBondByIdWebSocket(String id) {
        id = SimpleBondJsonParser.getBondIdFromJson(id);
        if (id.isEmpty()) {
            LOGGER.severe("Error getting bond ID: Bond ID is empty!");
            return List.of();
        }
        return bondService.getBondById(id);
    }

    @PutMapping("/{fixedRate}")
    public void publishAllBonds(@PathVariable Long fixedRate) {
        this.publishAllBondsService.setFixedRate(0L);
        Thread t = new Thread(publishAllBondsService, "publishAllBondsService");
        this.publishAllBondsService.setFixedRate(fixedRate);
        t.start();
    }
}
