package com.acme.shop.orders.order;

import com.acme.shop.errors.ErrorCode;

/** Thrown when an order names a currency outside the accepted set. */
public class UnknownCurrencyException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public UnknownCurrencyException() {
        super(ErrorCode.UNKNOWN_CURRENCY.name());
    }
}
