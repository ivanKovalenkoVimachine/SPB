package org.no.repository;

import org.no.model.Bond;

import java.util.*;
import java.util.random.RandomGenerator;

public class BondRepository {

    private static final RandomGenerator random = new Random();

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
            bonds.add(new Bond(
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
                    "2026-07-22T14:37:25Z",
                    random.nextDouble(1.00, 1000.00),
                    random.nextDouble(1.00, 1000.00),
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
            ));
        }
        return bonds;
    }

}
