package org.no.controller;

import org.no.model.Bond;
import org.no.service.BondService;
import org.no.utils.SimpleBondJsonParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.logging.Logger;

@RestController
@RequestMapping("/bond")
public class BondController {

    private static final Logger LOGGER = Logger.getLogger(BondController.class.getName());
    private final BondService bondService;
    private final SimpMessagingTemplate simpMessagingTemplate;

    @Autowired
    public BondController(BondService bondService, SimpMessagingTemplate simpMessagingTemplate) {
        this.bondService = bondService;
        this.simpMessagingTemplate = simpMessagingTemplate;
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

    @Scheduled(fixedRateString = "${spb.all_bonds.scheduler.fixedRate}")
    public void publishAllBonds() {
        List<Bond> bonds = bondService.getAllBonds();
        String destination = "/topic/all_bonds";
        simpMessagingTemplate.convertAndSend(destination, bonds);
    }
}
