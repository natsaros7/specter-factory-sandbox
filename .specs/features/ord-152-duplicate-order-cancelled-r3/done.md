# Pass list — ORD-152 task 1

1. `OrderOutboxIT` contains a new test method `should_publishOneOrderCancelled_when_orderIsCancelledTwice`, and the diff adds it in the same change as the `OrderService.cancel` fix. — [REQ-CXL-01] [REQ-CXL-02]
2. The test places an order and calls `cancel` twice on the same order, using the real `OrderService` path (no mock of `OrderService` and no mock of the event publisher that bypasses the outbox). — [REQ-CXL-01]
3. After the two calls, the test asserts that the event sink recorded exactly one `OrderCancelled` attempt for that order, checked by count for that order id, not just "at least one". — [REQ-CXL-01] [REQ-CXL-02]
4. The test asserts that the first `cancel` of the `PLACED` order produced that one `OrderCancelled`. For example, it checks the count is 1 after the first call, before the second call runs. — [REQ-CXL-02]
5. The test asserts that both `cancel` calls return status `CANCELLED`. — [REQ-CXL-01] [REQ-CXL-03]
6. Red check, from the diff: on the base code (`OrderService.java:54-59` publishes `new OrderCancelled(UUID.randomUUID(), ...)` on every call), the test's count assertion would see 2 events and fail. The assertion depends on the `eventId`-distinct publications, not on outbox dedup. — [REQ-CXL-01]
7. `OrderService.cancel` reads the order's current status before mutating. When it is already `CANCELLED`, it returns the order's DTO without calling `order.cancel()` and without calling `events.publishEvent(...)`. — [REQ-CXL-01]
8. When the status is not `CANCELLED`, the code path stays as on the base: `order.cancel()` followed by exactly one `events.publishEvent(new OrderCancelled(...))`. The event payload is unchanged. — [REQ-CXL-02]
9. The change to production code is limited to `OrderService.cancel`. `OrderEntity.cancel()`, `OrderController`, `PartnerOrdersService`, `OutboxRelay` and the public method signatures and return types stay as they are. No 409 or other new error response is added, and no version column or locking is added. — [REQ-CXL-03] (scope)
10. `OrderControllerIT` has no diff, and the orchestrator's Gates (`python3 .specs/kit/scripts/gates.py`) pass with it, including `OrderOutboxIT`. — [REQ-CXL-03]
11. The repeated cancel path returns the same DTO type the first cancel returns. The REST controller and the gRPC service map that DTO unchanged, so they still give `200` and `OrderReply` with status `CANCELLED`. You can check this from the unchanged controller and service code plus check 7. — [REQ-CXL-03]
12. The task line in `tasks.md` is ticked (`- [x] 1 …`). — [REQ-CXL-01]
