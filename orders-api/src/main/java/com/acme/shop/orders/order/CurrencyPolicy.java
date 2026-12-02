package com.acme.shop.orders.order;

import java.util.Set;
import org.springframework.stereotype.Component;

@Component
public class CurrencyPolicy {

    private static final Set<String> ACCEPTED = Set.of("EUR", "USD", "GBP");

    public void require(final String currency) {
        if (!ACCEPTED.contains(currency)) {
            throw new UnknownCurrencyException();
        }
    }
}
