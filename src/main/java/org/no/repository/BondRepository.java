package org.no.repository;

import org.no.config.BondGenConfig;
import org.no.model.Bond;
import org.no.model.BondBuyBy;

import java.util.*;
import java.util.logging.Logger;
import java.util.random.RandomGenerator;

public class BondRepository {

    private static final Logger LOGGER = Logger.getLogger(BondRepository.class.getName());
    private static final RandomGenerator random = new Random();
    private static BondGenConfig bondGenConfig = new BondGenConfig();

    private BondRepository() {
        // the sonar is yapping...
    }

    public static List<Bond> getSomeBonds() {
        final int bondsToGive = 5;
        return genListOfBonds(bondsToGive);
    }

    public static List<Bond> getBondById(String id) {
        List<Bond> bonds = genListOfBonds(2);
        return bonds.stream().filter(bond -> Objects.equals(bond.getBond(), id)).toList();
    }

    private static List<Bond> genListOfBonds(int bondsToGive) {
        final int defaultBondsToGive = 10;
        if (bondsToGive <= 0) {
            bondsToGive = defaultBondsToGive;
        }
        List<Bond> bonds = new ArrayList<>(bondsToGive);

        String[] bondsToChooseFrom = new String[]{"Government Bond", "Corporate Bond"};
        String[] iSINsToChooseFrom = new String[]{"US9128285M81", "XS2159123456"};
        String[] tickersToChooseFrom = new String[]{"US10Y", "ACME 5.25% 2030"};
        String[] currenciesToChooseFrom = new String[]{"USD", "EUR"};
        for (int i = 0; i < bondsToGive; ++i) {
            Bond bond = new Bond(
                    bondsToChooseFrom[random.nextInt(0, bondsToChooseFrom.length)],
                    iSINsToChooseFrom[random.nextInt(0, iSINsToChooseFrom.length)],
                    tickersToChooseFrom[random.nextInt(0, tickersToChooseFrom.length)],
                    currenciesToChooseFrom[random.nextInt(0, currenciesToChooseFrom.length)],
                    random.nextDouble(100.00, 120.00),
                    random.nextDouble(120.00, 140.00),
                    random.nextDouble(0.00, 1.00),
                    random.nextDouble(0.00, 1.00),
                    "2033-08-15",
                    "2026-07-24",
                    random.nextDouble(1.00, 1000.00),
                    random.nextDouble(1.00, 1000000.0),
                    random.nextDouble(1.00, 1000000.0),
                    random.nextDouble(1.00, 1000.0),
                    random.nextDouble(0.00, 1.0),
                    random.nextDouble(0.00, 1000000.0),
                    "2026-07-22T14:37:25Z",            // last_trade_time
                    random.nextDouble(1.00, 1000.00),   // bid_price
                    random.nextDouble(1.00, 1000.00),   // ask_price
                    random.nextDouble(1.00, 100000.00),
                    random.nextDouble(1.00, 100000.00),
                    random.nextDouble(0.00, 1.00),
                    random.nextDouble(0.00, 1.0000),
                    random.nextDouble(0.0001, 1.0000),
                    random.nextDouble(0.0001, 1.0000),
                    random.nextDouble(0.0001, 1.0000),
                    random.nextDouble(0.0001, 1.0000),
                    random.nextDouble(0.0001, 1.0000),
                    random.nextDouble(0.0001, 1.0000),
                    random.nextDouble(0.0001, 10.00),
                    random.nextDouble(0.0001, 10.00),
                    random.nextDouble(0.0001, 10.00),
                    random.nextDouble(0.0001, 100.00),
                    Arrays.asList("BUY 104.10 x 25000", "SELL 104.14 x 18000", "BUY 104.08 x 12000"),
                    Arrays.asList("Market depth L2+ summary...", " Market depth 3..."),
                    random.nextInt(0, 10),
                    random.nextDouble(0.01, 1000.00),
                    random.nextDouble(0.01, 1000.00),
                    random.nextDouble(0.01, 100000.00),
                    random.nextDouble(0.01, 100000.00),

                    random.nextDouble(0.01, 1000.00),
                    random.nextDouble(0.01, 100000.00),
                    random.nextDouble(0.01, 1.0),
                    random.nextDouble(0.01, 1000.0),
                    random.nextDouble(0.01, 100000.0),
                    random.nextDouble(0.01, 1.0),

                    random.nextDouble(0.01, 1000.00),
                    random.nextDouble(0.01, 100000.00),
                    random.nextDouble(0.01, 1.0),
                    random.nextDouble(0.01, 1000.0),
                    random.nextDouble(0.01, 100000.0),
                    random.nextDouble(0.01, 1.0),

                    random.nextDouble(0.01, 1000.00),
                    random.nextDouble(0.01, 100000.00),
                    random.nextDouble(0.01, 1.0),
                    random.nextDouble(0.01, 1000.0),
                    random.nextDouble(0.01, 100000.0),
                    random.nextDouble(0.01, 1.0)
            );
            if (getBondGenConfig().getBondBuyBy() == BondBuyBy.PRICE) {
                LOGGER.info("gen buy by: "+ getBondGenConfig().getBondBuyBy());
                if (bond.getAsk_price() > bond.getBid_price()) {
                    i--;
                } else {
                    bonds.add(bond);
                }
            } else if (getBondGenConfig().getBondBuyBy() == BondBuyBy.TIR) {
                LOGGER.info("gen buy by: "+ getBondGenConfig().getBondBuyBy());
                if (bond.getAsk_price() < bond.getBid_price()) {
                    i--;
                } else {
                    bonds.add(bond);
                }
            } else {
                LOGGER.severe("Could not gen bonds");
                System.exit(1);
            }
        }
        return bonds;
    }

    public static BondGenConfig getBondGenConfig() {
        return bondGenConfig;
    }

    public static void setBondGenConfig(BondGenConfig bondGenConfig) {
        BondRepository.bondGenConfig = bondGenConfig;
    }
}
