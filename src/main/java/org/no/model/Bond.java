package org.no.model;

import java.util.List;

public class Bond {
    private String bond;
    private String isin;
    private String ticker;
    private String currency;
    private double clean_price;
    private double dirty_price;
    private double accrued_interest;
    private double coupon_rate;
    private String maturity_date; // ISO-8601
    private String settlement_date; // ISO-8601
    private double face_value;
    private double nominal_amount;
    private double cash_amount;
    private double last_price;
    private double last_yield;
    private double traded_volume;
    private String last_trade_time; // ISO-8601
    private double bid_price;
    private double ask_price;
    private double bid_size;
    private double ask_size;
    private double bid_ask_spread;
    private double yield;
    private double yield_to_maturity;
    private double bid_yield;
    private double ask_yield;
    private double current_yield;
    private double yield_to_call;
    private double yield_to_worst;
    private double duration;
    private double modified_duration;
    private double macaulay_duration;
    private double convexity;
    private List<String> order_book;
    private List<String> market_depth;
    private int level;
    private double best_bid;
    private double best_ask;
    private double bid_depth;
    private double ask_depth;

    private double bid_price_l1;
    private double bid_size_l1;
    private double bid_yield_l1;
    private double ask_price_l1;
    private double ask_size_l1;
    private double ask_yield_l1;

    private double bid_price_l2;
    private double bid_size_l2;
    private double bid_yield_l2;
    private double ask_price_l2;
    private double ask_size_l2;
    private double ask_yield_l2;

    private double bid_price_l3;
    private double bid_size_l3;
    private double bid_yield_l3;
    private double ask_price_l3;
    private double ask_size_l3;
    private double ask_yield_l3;

    public Bond(String bond, String isin, String ticker, String currency, double clean_price, double dirty_price, double accrued_interest, double coupon_rate, String maturity_date, String settlement_date, double face_value, double nominal_amount, double cash_amount, double last_price, double last_yield, double traded_volume, String last_trade_time, double bid_price, double ask_price, double bid_size, double ask_size, double bid_ask_spread, double yield, double yield_to_maturity, double bid_yield, double ask_yield, double current_yield, double yield_to_call, double yield_to_worst, double duration, double modified_duration, double macaulay_duration, double convexity, List<String> order_book, List<String> market_depth, int level, double best_bid, double best_ask, double bid_depth, double ask_depth, double bid_price_l1, double bid_size_l1, double bid_yield_l1, double ask_price_l1, double ask_size_l1, double ask_yield_l1, double bid_price_l2, double bid_size_l2, double bid_yield_l2, double ask_price_l2, double ask_size_l2, double ask_yield_l2, double bid_price_l3, double bid_size_l3, double bid_yield_l3, double ask_price_l3, double ask_size_l3, double ask_yield_l3) {
        this.bond = bond;
        this.isin = isin;
        this.ticker = ticker;
        this.currency = currency;
        this.clean_price = clean_price;
        this.dirty_price = dirty_price;
        this.accrued_interest = accrued_interest;
        this.coupon_rate = coupon_rate;
        this.maturity_date = maturity_date;
        this.settlement_date = settlement_date;
        this.face_value = face_value;
        this.nominal_amount = nominal_amount;
        this.cash_amount = cash_amount;
        this.last_price = last_price;
        this.last_yield = last_yield;
        this.traded_volume = traded_volume;
        this.last_trade_time = last_trade_time;
        this.bid_price = bid_price;
        this.ask_price = ask_price;
        this.bid_size = bid_size;
        this.ask_size = ask_size;
        this.bid_ask_spread = bid_ask_spread;
        this.yield = yield;
        this.yield_to_maturity = yield_to_maturity;
        this.bid_yield = bid_yield;
        this.ask_yield = ask_yield;
        this.current_yield = current_yield;
        this.yield_to_call = yield_to_call;
        this.yield_to_worst = yield_to_worst;
        this.duration = duration;
        this.modified_duration = modified_duration;
        this.macaulay_duration = macaulay_duration;
        this.convexity = convexity;
        this.order_book = order_book;
        this.market_depth = market_depth;
        this.level = level;
        this.best_bid = best_bid;
        this.best_ask = best_ask;
        this.bid_depth = bid_depth;
        this.ask_depth = ask_depth;
        this.bid_price_l1 = bid_price_l1;
        this.bid_size_l1 = bid_size_l1;
        this.bid_yield_l1 = bid_yield_l1;
        this.ask_price_l1 = ask_price_l1;
        this.ask_size_l1 = ask_size_l1;
        this.ask_yield_l1 = ask_yield_l1;
        this.bid_price_l2 = bid_price_l2;
        this.bid_size_l2 = bid_size_l2;
        this.bid_yield_l2 = bid_yield_l2;
        this.ask_price_l2 = ask_price_l2;
        this.ask_size_l2 = ask_size_l2;
        this.ask_yield_l2 = ask_yield_l2;
        this.bid_price_l3 = bid_price_l3;
        this.bid_size_l3 = bid_size_l3;
        this.bid_yield_l3 = bid_yield_l3;
        this.ask_price_l3 = ask_price_l3;
        this.ask_size_l3 = ask_size_l3;
        this.ask_yield_l3 = ask_yield_l3;
    }

    public String getBond() {
        return bond;
    }

    public void setBond(String bond) {
        this.bond = bond;
    }

    public String getIsin() {
        return isin;
    }

    public void setIsin(String isin) {
        this.isin = isin;
    }

    public String getTicker() {
        return ticker;
    }

    public void setTicker(String ticker) {
        this.ticker = ticker;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getClean_price() {
        return clean_price;
    }

    public void setClean_price(double clean_price) {
        this.clean_price = clean_price;
    }

    public double getDirty_price() {
        return dirty_price;
    }

    public void setDirty_price(double dirty_price) {
        this.dirty_price = dirty_price;
    }

    public double getAccrued_interest() {
        return accrued_interest;
    }

    public void setAccrued_interest(double accrued_interest) {
        this.accrued_interest = accrued_interest;
    }

    public double getCoupon_rate() {
        return coupon_rate;
    }

    public void setCoupon_rate(double coupon_rate) {
        this.coupon_rate = coupon_rate;
    }

    public String getMaturity_date() {
        return maturity_date;
    }

    public void setMaturity_date(String maturity_date) {
        this.maturity_date = maturity_date;
    }

    public String getSettlement_date() {
        return settlement_date;
    }

    public void setSettlement_date(String settlement_date) {
        this.settlement_date = settlement_date;
    }

    public double getFace_value() {
        return face_value;
    }

    public void setFace_value(double face_value) {
        this.face_value = face_value;
    }

    public double getNominal_amount() {
        return nominal_amount;
    }

    public void setNominal_amount(double nominal_amount) {
        this.nominal_amount = nominal_amount;
    }

    public double getCash_amount() {
        return cash_amount;
    }

    public void setCash_amount(double cash_amount) {
        this.cash_amount = cash_amount;
    }

    public double getLast_price() {
        return last_price;
    }

    public void setLast_price(double last_price) {
        this.last_price = last_price;
    }

    public double getLast_yield() {
        return last_yield;
    }

    public void setLast_yield(double last_yield) {
        this.last_yield = last_yield;
    }

    public double getTraded_volume() {
        return traded_volume;
    }

    public void setTraded_volume(double traded_volume) {
        this.traded_volume = traded_volume;
    }

    public String getLast_trade_time() {
        return last_trade_time;
    }

    public void setLast_trade_time(String last_trade_time) {
        this.last_trade_time = last_trade_time;
    }

    public double getBid_price() {
        return bid_price;
    }

    public void setBid_price(double bid_price) {
        this.bid_price = bid_price;
    }

    public double getAsk_price() {
        return ask_price;
    }

    public void setAsk_price(double ask_price) {
        this.ask_price = ask_price;
    }

    public double getBid_size() {
        return bid_size;
    }

    public void setBid_size(double bid_size) {
        this.bid_size = bid_size;
    }

    public double getAsk_size() {
        return ask_size;
    }

    public void setAsk_size(double ask_size) {
        this.ask_size = ask_size;
    }

    public double getBid_ask_spread() {
        return bid_ask_spread;
    }

    public void setBid_ask_spread(double bid_ask_spread) {
        this.bid_ask_spread = bid_ask_spread;
    }

    public double getYield() {
        return yield;
    }

    public void setYield(double yield) {
        this.yield = yield;
    }

    public double getYield_to_maturity() {
        return yield_to_maturity;
    }

    public void setYield_to_maturity(double yield_to_maturity) {
        this.yield_to_maturity = yield_to_maturity;
    }

    public double getBid_yield() {
        return bid_yield;
    }

    public void setBid_yield(double bid_yield) {
        this.bid_yield = bid_yield;
    }

    public double getAsk_yield() {
        return ask_yield;
    }

    public void setAsk_yield(double ask_yield) {
        this.ask_yield = ask_yield;
    }

    public double getCurrent_yield() {
        return current_yield;
    }

    public void setCurrent_yield(double current_yield) {
        this.current_yield = current_yield;
    }

    public double getYield_to_call() {
        return yield_to_call;
    }

    public void setYield_to_call(double yield_to_call) {
        this.yield_to_call = yield_to_call;
    }

    public double getYield_to_worst() {
        return yield_to_worst;
    }

    public void setYield_to_worst(double yield_to_worst) {
        this.yield_to_worst = yield_to_worst;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    public double getModified_duration() {
        return modified_duration;
    }

    public void setModified_duration(double modified_duration) {
        this.modified_duration = modified_duration;
    }

    public double getMacaulay_duration() {
        return macaulay_duration;
    }

    public void setMacaulay_duration(double macaulay_duration) {
        this.macaulay_duration = macaulay_duration;
    }

    public double getConvexity() {
        return convexity;
    }

    public void setConvexity(double convexity) {
        this.convexity = convexity;
    }

    public List<String> getOrder_book() {
        return order_book;
    }

    public void setOrder_book(List<String> order_book) {
        this.order_book = order_book;
    }

    public List<String> getMarket_depth() {
        return market_depth;
    }

    public void setMarket_depth(List<String> market_depth) {
        this.market_depth = market_depth;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public double getBest_bid() {
        return best_bid;
    }

    public void setBest_bid(double best_bid) {
        this.best_bid = best_bid;
    }

    public double getBest_ask() {
        return best_ask;
    }

    public void setBest_ask(double best_ask) {
        this.best_ask = best_ask;
    }

    public double getBid_depth() {
        return bid_depth;
    }

    public void setBid_depth(double bid_depth) {
        this.bid_depth = bid_depth;
    }

    public double getAsk_depth() {
        return ask_depth;
    }

    public void setAsk_depth(double ask_depth) {
        this.ask_depth = ask_depth;
    }

    public double getBid_price_l1() {
        return bid_price_l1;
    }

    public void setBid_price_l1(double bid_price_l1) {
        this.bid_price_l1 = bid_price_l1;
    }

    public double getBid_size_l1() {
        return bid_size_l1;
    }

    public void setBid_size_l1(double bid_size_l1) {
        this.bid_size_l1 = bid_size_l1;
    }

    public double getBid_yield_l1() {
        return bid_yield_l1;
    }

    public void setBid_yield_l1(double bid_yield_l1) {
        this.bid_yield_l1 = bid_yield_l1;
    }

    public double getAsk_price_l1() {
        return ask_price_l1;
    }

    public void setAsk_price_l1(double ask_price_l1) {
        this.ask_price_l1 = ask_price_l1;
    }

    public double getAsk_size_l1() {
        return ask_size_l1;
    }

    public void setAsk_size_l1(double ask_size_l1) {
        this.ask_size_l1 = ask_size_l1;
    }

    public double getAsk_yield_l1() {
        return ask_yield_l1;
    }

    public void setAsk_yield_l1(double ask_yield_l1) {
        this.ask_yield_l1 = ask_yield_l1;
    }

    public double getBid_price_l2() {
        return bid_price_l2;
    }

    public void setBid_price_l2(double bid_price_l2) {
        this.bid_price_l2 = bid_price_l2;
    }

    public double getBid_size_l2() {
        return bid_size_l2;
    }

    public void setBid_size_l2(double bid_size_l2) {
        this.bid_size_l2 = bid_size_l2;
    }

    public double getBid_yield_l2() {
        return bid_yield_l2;
    }

    public void setBid_yield_l2(double bid_yield_l2) {
        this.bid_yield_l2 = bid_yield_l2;
    }

    public double getAsk_price_l2() {
        return ask_price_l2;
    }

    public void setAsk_price_l2(double ask_price_l2) {
        this.ask_price_l2 = ask_price_l2;
    }

    public double getAsk_size_l2() {
        return ask_size_l2;
    }

    public void setAsk_size_l2(double ask_size_l2) {
        this.ask_size_l2 = ask_size_l2;
    }

    public double getAsk_yield_l2() {
        return ask_yield_l2;
    }

    public void setAsk_yield_l2(double ask_yield_l2) {
        this.ask_yield_l2 = ask_yield_l2;
    }

    public double getBid_price_l3() {
        return bid_price_l3;
    }

    public void setBid_price_l3(double bid_price_l3) {
        this.bid_price_l3 = bid_price_l3;
    }

    public double getBid_size_l3() {
        return bid_size_l3;
    }

    public void setBid_size_l3(double bid_size_l3) {
        this.bid_size_l3 = bid_size_l3;
    }

    public double getBid_yield_l3() {
        return bid_yield_l3;
    }

    public void setBid_yield_l3(double bid_yield_l3) {
        this.bid_yield_l3 = bid_yield_l3;
    }

    public double getAsk_price_l3() {
        return ask_price_l3;
    }

    public void setAsk_price_l3(double ask_price_l3) {
        this.ask_price_l3 = ask_price_l3;
    }

    public double getAsk_size_l3() {
        return ask_size_l3;
    }

    public void setAsk_size_l3(double ask_size_l3) {
        this.ask_size_l3 = ask_size_l3;
    }

    public double getAsk_yield_l3() {
        return ask_yield_l3;
    }

    public void setAsk_yield_l3(double ask_yield_l3) {
        this.ask_yield_l3 = ask_yield_l3;
    }

    @Override
    public String toString() {
        return "Bond{" +
                "bond='" + bond + '\'' +
                ", isin='" + isin + '\'' +
                ", ticker='" + ticker + '\'' +
                ", currency='" + currency + '\'' +
                ", clean_price=" + clean_price +
                ", dirty_price=" + dirty_price +
                ", accrued_interest=" + accrued_interest +
                ", coupon_rate=" + coupon_rate +
                ", maturity_date='" + maturity_date + '\'' +
                ", settlement_date='" + settlement_date + '\'' +
                ", face_value=" + face_value +
                ", nominal_amount=" + nominal_amount +
                ", cash_amount=" + cash_amount +
                ", last_price=" + last_price +
                ", last_yield=" + last_yield +
                ", traded_volume=" + traded_volume +
                ", last_trade_time='" + last_trade_time + '\'' +
                ", bid_price=" + bid_price +
                ", ask_price=" + ask_price +
                ", bid_size=" + bid_size +
                ", ask_size=" + ask_size +
                ", bid_ask_spread=" + bid_ask_spread +
                ", yield=" + yield +
                ", yield_to_maturity=" + yield_to_maturity +
                ", bid_yield=" + bid_yield +
                ", ask_yield=" + ask_yield +
                ", current_yield=" + current_yield +
                ", yield_to_call=" + yield_to_call +
                ", yield_to_worst=" + yield_to_worst +
                ", duration=" + duration +
                ", modified_duration=" + modified_duration +
                ", macaulay_duration=" + macaulay_duration +
                ", convexity=" + convexity +
                ", order_book=" + order_book +
                ", market_depth=" + market_depth +
                ", level=" + level +
                ", best_bid=" + best_bid +
                ", best_ask=" + best_ask +
                ", bid_depth=" + bid_depth +
                ", ask_depth=" + ask_depth +
                ", bid_price_l1=" + bid_price_l1 +
                ", bid_size_l1=" + bid_size_l1 +
                ", bid_yield_l1=" + bid_yield_l1 +
                ", ask_price_l1=" + ask_price_l1 +
                ", ask_size_l1=" + ask_size_l1 +
                ", ask_yield_l1=" + ask_yield_l1 +
                ", bid_price_l2=" + bid_price_l2 +
                ", bid_size_l2=" + bid_size_l2 +
                ", bid_yield_l2=" + bid_yield_l2 +
                ", ask_price_l2=" + ask_price_l2 +
                ", ask_size_l2=" + ask_size_l2 +
                ", ask_yield_l2=" + ask_yield_l2 +
                ", bid_price_l3=" + bid_price_l3 +
                ", bid_size_l3=" + bid_size_l3 +
                ", bid_yield_l3=" + bid_yield_l3 +
                ", ask_price_l3=" + ask_price_l3 +
                ", ask_size_l3=" + ask_size_l3 +
                ", ask_yield_l3=" + ask_yield_l3 +
                '}';
    }
}
