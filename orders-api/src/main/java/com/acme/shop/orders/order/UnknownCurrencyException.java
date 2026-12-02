package com.acme.shop.orders.order;

import com.acme.shop.errors.ErrorCode;

/** The order's currency is outside the accepted set; adapters map it to their own error. */
public class UnknownCurrencyException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public UnknownCurrencyException() {
        super(ErrorCode.UNKNOWN_CURRENCY.name());
    }
}
