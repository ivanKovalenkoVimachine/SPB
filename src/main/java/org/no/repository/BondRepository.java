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
    private static final int DEFAULT_BONDS_SZ = 5;
    private static BondGenConfig bondGenConfig = new BondGenConfig();
    private static List<Bond> bonds = new ArrayList<>(DEFAULT_BONDS_SZ);

    private static boolean isFirstGen = true;

    private BondRepository() {
        bonds = getSomeBonds();
    }

    public static List<Bond> getSomeBonds() {
        final int bondsToGive = -1;
        return isFirstGen ? genListOfBonds(bondsToGive) : regenListOfBonds();
    }

    public static List<Bond> getBondById(String id) {
        List<Bond> bonds = genListOfBonds(2);
        return bonds.stream().filter(bond -> Objects.equals(bond.getBond(), id)).toList();
    }

    private static List<Bond> genListOfBonds(int bondsToGive) {
        String[] bondsToChooseFrom = new String[]{"Government Bond 10 years", "Government Bond 5 years", "Apple", "Microsoft", "Amazon"};
        String[] iSINsToChooseFrom = new String[]{"US9128285M81", "XS2159123456", "US0378331005", "US5949181045", "US0231351067"};
        String[] tickersToChooseFrom = new String[]{"US10Y", "US5Y", "AAPL", "MSFT", "AMZN"};
        String[] currenciesToChooseFrom = new String[]{"USD", "USD", "EUR", "EUR", "EUR"};
        String[] maturityDates = new String[]{"2036-08-20", "2031-08-20", "2027-08-29", "2045-12-20", "2054-11-12"};

        final int maxBondsToGive = bondsToChooseFrom.length;
        if (bondsToGive <= 0 || bondsToGive > maxBondsToGive) {
            bondsToGive = maxBondsToGive;
        }

        for (int i = 0; i < bondsToGive; ++i) {
            Bond bond = new Bond(
                    bondsToChooseFrom[i],
                    iSINsToChooseFrom[i],
                    tickersToChooseFrom[i],
                    currenciesToChooseFrom[i],
                    random.nextDouble(100.00, 120.00),
                    random.nextDouble(120.00, 140.00),
                    random.nextDouble(0.00, 1.00),
                    random.nextDouble(0.00, 1.00),
                    maturityDates[i],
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
            bond.setBid_price(bond.getAsk_price());
            bondChangePrices(bond);
            if (bond.getBid_price() == bond.getAsk_price()) {
                LOGGER.severe("Could not bondChangePrices (bond.getBid_price() == bond.getAsk_price)");
                System.exit(1);
            }
            bonds.add(bond);
        }
        isFirstGen = false;
        return bonds;
    }

    private static List<Bond> regenListOfBonds() {
        for (Bond b : bonds) {
            bondChangePrices(b);
        }
        return bonds;
    }

    private static void bondChangePrices(Bond bond) {
        boolean isFirstChange = bond.getAsk_price() == bond.getBid_price();

        double priceOnePercent = bond.getAsk_price() / 100;
        int minPercentage = getBondGenConfig().getSpread_per_cent()[0];
        int maxPercentage = getBondGenConfig().getSpread_per_cent()[1];
        int randomPercentage = random.nextInt(minPercentage, maxPercentage);

        BondBuyBy bondBuyByToRestoreAfterTheLoop = getBondGenConfig().getBondBuyBy();
        LOGGER.info("before loop: " + getBondGenConfig().getBondBuyBy());
        LOGGER.info("bond bid price before: " + bond.getBid_price());
        LOGGER.info("bond ask price before: " + bond.getBid_price());
        LOGGER.info("bond spread before:    " + bond.getBid_ask_spread());
        LOGGER.info("**************************************************");

        bond.setBid_ask_spread(priceOnePercent * randomPercentage);
        while (true) {
            switch (getBondGenConfig().getBondBuyBy()) {
                case BondBuyBy.PRICE -> {
                    LOGGER.info("PRICE");
                    bond.setBid_price(bond.getAsk_price() - bond.getBid_ask_spread());
                }
                case BondBuyBy.TIR -> {
                    LOGGER.info("TIR");
                    bond.setBid_price(bond.getAsk_price() + bond.getBid_ask_spread());
                }
                case BondBuyBy.SOME -> {
                    if (isFirstChange) {
                        getBondGenConfig().setBondBuyBy(BondBuyBy.randomBuy()); // maybe exclude SOME?
                    } else {
                        if (bond.getAsk_price() > bond.getBid_price()) {
                            getBondGenConfig().setBondBuyBy(BondBuyBy.PRICE);
                        } else {
                            getBondGenConfig().setBondBuyBy(BondBuyBy.TIR);
                        }
                    }
                    continue;
                }
                default -> {
                    LOGGER.severe("bondChangePrices failed");
                    System.exit(1);
                }
            }
            break;
        }
        getBondGenConfig().setBondBuyBy(bondBuyByToRestoreAfterTheLoop);
        LOGGER.info("after loop: " + getBondGenConfig().getBondBuyBy());
        LOGGER.info("bond bid price after: " + bond.getBid_price());
        LOGGER.info("bond ask price after: " + bond.getBid_price());
        LOGGER.info("bond spread after:    " + bond.getBid_ask_spread());
        LOGGER.info("**************************************************");
    }

    public static BondGenConfig getBondGenConfig() {
        return bondGenConfig;
    }

    public static void setBondGenConfig(BondGenConfig bondGenConfig) {
        BondRepository.bondGenConfig = bondGenConfig;
    }
}
