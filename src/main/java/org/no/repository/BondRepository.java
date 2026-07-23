package org.no.repository;

import org.no.model.Bond;

import java.util.Arrays;
import java.util.List;

public class BondRepository {

    public static final List<Bond> BOND_LIST = List.of(
            new Bond(
                    "Government Bond",
                    "US9128285M81",
                    "US10Y",
                    "USD",
                    103.47,          // clean_price
                    104.12,          // dirty_price
                    0.65,            // accrued_interest
                    0.0425,          // coupon_rate
                    "2033-08-15",   // maturity_date
                    "2026-07-24",   // settlement_date
                    100.0,           // face_value
                    1000000.0,       // nominal_amount
                    1041200.0,      // cash_amount
                    104.12,         // last_price
                    0.0398,         // last_yield
                    285000.0,       // traded_volume
                    "2026-07-22T14:37:25Z", // last_trade_time
                    104.10,         // bid_price
                    104.14,         // ask_price
                    25000.0,        // bid_size
                    18000.0,        // ask_size
                    0.04,           // bid_ask_spread
                    0.0401,         // yield
                    0.0399,         // yield_to_maturity
                    0.0400,         // bid_yield
                    0.0402,         // ask_yield
                    0.0358,         // current_yield
                    0.0387,         // yield_to_call
                    0.0391,         // yield_to_worst
                    7.85,           // duration
                    7.70,           // modified_duration
                    7.91,           // macaulay_duration
                    56.3,           // convexity
                    Arrays.asList("BUY 104.10 x 25000", "SELL 104.14 x 18000", "BUY 104.08 x 12000"),
                    Arrays.asList("Market depth L2+ summary..."),
                    3,              // level
                    104.10,         // best_bid
                    104.14,         // best_ask
                    67000.0,        // bid_depth
                    52000.0,        // ask_depth

                    104.10,         // bid_price_l1
                    25000.0,        // bid_size_l1
                    0.0400,         // bid_yield_l1
                    104.14,         // ask_price_l1
                    18000.0,        // ask_size_l1
                    0.0402,         // ask_yield_l1

                    104.08,         // bid_price_l2
                    12000.0,        // bid_size_l2
                    0.0401,         // bid_yield_l2
                    104.16,         // ask_price_l2
                    14000.0,        // ask_size_l2
                    0.0403,         // ask_yield_l2

                    104.06,         // bid_price_l3
                    9000.0,         // bid_size_l3
                    0.0402,         // bid_yield_l3
                    104.18,         // ask_price_l3
                    11000.0,        // ask_size_l3
                    0.0404          // ask_yield_l3
            ),
            new Bond(
                    "Corporate Bond",
                    "XS2159123456",
                    "ACME 5.25% 2030",
                    "EUR",
                    98.62,            // clean_price
                    99.41,            // dirty_price
                    0.79,             // accrued_interest
                    0.0525,           // coupon_rate
                    "2030-11-01",    // maturity_date
                    "2026-07-24",     // settlement_date
                    100.0,            // face_value
                    2500000.0,        // nominal_amount
                    2485250.0,       // cash_amount
                    99.41,            // last_price
                    0.0632,          // last_yield
                    124500.0,       // traded_volume
                    "2026-07-22T09:15:03Z", // last_trade_time
                    99.35,           // bid_price
                    99.47,           // ask_price
                    42000.0,         // bid_size
                    31000.0,         // ask_size
                    0.12,            // bid_ask_spread
                    0.0635,          // yield
                    0.0619,          // yield_to_maturity
                    0.0634,          // bid_yield
                    0.0636,          // ask_yield
                    0.0541,          // current_yield
                    0.0650,          // yield_to_call
                    0.0607,          // yield_to_worst
                    4.32,            // duration
                    4.25,            // modified_duration
                    4.35,            // macaulay_duration
                    28.7,            // convexity
                    Arrays.asList("SELL 99.47 x 31000", "BUY 99.35 x 42000", "BUY 99.30 x 15000"),
                    Arrays.asList("EUR bond L2 depth snapshot..."),
                    2,               // level
                    99.35,           // best_bid
                    99.47,           // best_ask
                    98000.0,         // bid_depth
                    72000.0,         // ask_depth

                    99.35,           // bid_price_l1
                    42000.0,         // bid_size_l1
                    0.0634,          // bid_yield_l1
                    99.47,           // ask_price_l1
                    31000.0,         // ask_size_l1
                    0.0636,          // ask_yield_l1

                    99.30,           // bid_price_l2
                    15000.0,         // bid_size_l2
                    0.0637,          // bid_yield_l2
                    99.52,           // ask_price_l2
                    18000.0,         // ask_size_l2
                    0.0633,          // ask_yield_l2

                    99.25,           // bid_price_l3
                    10000.0,         // bid_size_l3
                    0.0639,          // bid_yield_l3
                    99.57,           // ask_price_l3
                    12000.0,         // ask_size_l3
                    0.0631           // ask_yield_l3
            )
    );

    private BondRepository() {
    }

}
