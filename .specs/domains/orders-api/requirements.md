# orders-api — Requirements (as-built)

Upstream coverage: [`../../system/traceability.md`](../../system/traceability.md).

| ID | Capability | Evidence | Upstream |
|---|---|---|---|
| [REQ-ORD-01] | Create, read, list and cancel orders over REST | `OrderController.java`, `OrderControllerIT` | — |
| [REQ-ORD-02] | An accepted order is never lost, even if publishing fails; it is published at least once and each event carries an id so a consumer can drop repeats | `OutboxRelay.java`, `OrderOutboxIT` | CON-REQ-021 |
| [REQ-ORD-03] | Partner calls are authenticated by mTLS subject → partner mapping | `GrpcSecurityFilter.java:43,54` | CON-REQ-014 |
| [REQ-ORD-04] | Partner requests carry a `timestamp` (presence only; see D1) | `orders.proto:20` | CON-REQ-015 (🔴) |

Notes:

- [REQ-ORD-01] cancel: cancelling an order that is already `CANCELLED` returns the order unchanged and publishes no `OrderCancelled` event. Source: [REQ-CXL-01], feature `ord-152-duplicate-order-cancelled` (ORD-152). Test: `OrderOutboxIT.should_publishOneOrderCancelled_when_orderIsCancelledTwice`.
