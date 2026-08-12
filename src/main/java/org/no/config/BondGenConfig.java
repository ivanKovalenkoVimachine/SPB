package org.no.config;

import org.no.model.BondBuyBy;

public class BondGenConfig {

    private BondBuyBy bondBuyBy;

    public BondGenConfig() {
        this.bondBuyBy = BondBuyBy.PRICE;
    }

    public BondBuyBy getBondBuyBy() {
        return bondBuyBy;
    }

    public void setBondBuyBy(BondBuyBy bondBuyBy) {
        this.bondBuyBy = bondBuyBy;
    }
}
