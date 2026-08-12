package org.no.model;

public enum BondBuyBy {
    PRICE, // bid_price > ask_price (Bond)
    TIR,   // bid_price < ask_price (Bond)
}
