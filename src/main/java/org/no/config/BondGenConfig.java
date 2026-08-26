package org.no.config;

import org.no.model.BondBuyBy;

public class BondGenConfig {

    private BondBuyBy bondBuyBy;
    public static int SPREAD_MIN = 1;
    public static int SPREAD_MAX = 10;
    private int[] spread_per_cent;

    public BondGenConfig() {
        this.bondBuyBy = BondBuyBy.SOME;
        this.spread_per_cent = new int[]{SPREAD_MIN, SPREAD_MAX};
    }

    public BondBuyBy getBondBuyBy() {
        return bondBuyBy;
    }

    public void setBondBuyBy(BondBuyBy bondBuyBy) {
        this.bondBuyBy = bondBuyBy;
    }

    public int[] getSpread_per_cent() {
        return spread_per_cent;
    }

    public void setSpread_per_cent(int[] spread_per_cent) {
        this.spread_per_cent = spread_per_cent;
    }
}
