package org.no.model;

import java.util.List;
import java.util.Random;

public enum BondBuyBy {
    PRICE, // bid_price < ask_price (Bond) <--!!!
    TIR,   // bid_price > ask_price (Bond)
    SOME;  // (some of the values above)

    private static final List<BondBuyBy> VALUES = List.of(values());
    private static final int SIZE = VALUES.size();
    private static final Random RANDOM = new Random();

    public static BondBuyBy randomBuy() {
        return VALUES.get(RANDOM.nextInt(SIZE));
    }
}
