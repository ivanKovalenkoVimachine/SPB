package org.no.controller;

import org.no.config.BondGenConfig;
import org.no.model.Bond;
import org.no.model.BondBuyBy;
import org.no.repository.BondRepository;
import org.no.service.BondService;
import org.no.service.PublishAllBondsService;
import org.no.utils.SimpleBondJsonParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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
    private BondGenConfig bondGenConfig;

    @Autowired
    public BondController(BondService bondService, SimpMessagingTemplate simpMessagingTemplate, PublishAllBondsService publishAllBondsService) {
        this.bondService = bondService;
        this.publishAllBondsService = publishAllBondsService;
        this.bondGenConfig = new BondGenConfig();
    }

    @PutMapping("/buy-by-tir")
    public ResponseEntity<String> buyByTIR() {
        BondBuyBy bondBuyBy = BondBuyBy.TIR;
        this.bondGenConfig.setBondBuyBy(bondBuyBy);
        BondRepository.setBondGenConfig(bondGenConfig);
        LOGGER.info("BondBuyBy is set to: " + bondGenConfig.getBondBuyBy());
        return ResponseEntity.ok(bondGenConfig.getBondBuyBy().toString());
    }

    @PutMapping("/buy-by-price")
    public ResponseEntity<String> buyByPRICE() {
        BondBuyBy bondBuyBy = BondBuyBy.PRICE;
        this.bondGenConfig.setBondBuyBy(bondBuyBy);
        BondRepository.setBondGenConfig(bondGenConfig);
        LOGGER.info("BondBuyBy is set to: " + bondGenConfig.getBondBuyBy());
        return ResponseEntity.ok(bondGenConfig.getBondBuyBy().toString());
    }

    @PutMapping("/buy-by-some")
    public ResponseEntity<String> buyByNone() {
        BondBuyBy bondBuyBy = BondBuyBy.SOME;
        this.bondGenConfig.setBondBuyBy(bondBuyBy);
        BondRepository.setBondGenConfig(bondGenConfig);
        LOGGER.info("BondBuyBy is set to: " + bondGenConfig.getBondBuyBy());
        return ResponseEntity.ok(bondGenConfig.getBondBuyBy().toString());
    }

    @PutMapping("/buy-by-percentage/{min}/{max}")
    public ResponseEntity<String> buyByPercentageMinMax(@PathVariable int min, @PathVariable int max) {
        if (min < BondGenConfig.SPREAD_MIN || max < BondGenConfig.SPREAD_MIN) {
            throw new IllegalArgumentException("Invalid percentage!!!");
        }
        this.bondGenConfig.setSpread_per_cent(new int[]{min, max});
        BondRepository.setBondGenConfig(bondGenConfig);
        LOGGER.info(String.format("BondBuyBy percentage min=%d, max=%d", min, max));
        return ResponseEntity.ok(bondGenConfig.getBondBuyBy().toString());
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
