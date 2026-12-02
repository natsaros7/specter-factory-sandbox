# Pass list: Task 2 — Spec sync `domains/orders-api/requirements.md` (REQ-ORD-01 note) — [REQ-CXL-01]

1. The diff modifies `.specs/domains/orders-api/requirements.md` and adds a note attached to the REQ-ORD-01 entry (in its row, or directly under it). [REQ-CXL-01]
2. The note says that cancelling an order that is already `CANCELLED` returns the order unchanged and publishes no `OrderCancelled` event. [REQ-CXL-01]
3. The note traces its source by naming `REQ-CXL-01` and/or the feature `ord-152-duplicate-order-cancelled-r3` / ORD-152. [REQ-CXL-01]
4. The note matches the feature's scope. It does not say a repeated cancel is rejected or returns 409, and it does not say concurrent first cancels are deduplicated or locked, because both are Out of scope or Open decisions in the feature's requirements. [REQ-CXL-01]
5. The rest of REQ-ORD-01 stays as it was: the existing requirement text and the acceptance reference are unchanged, and only the note is added. The other REQ rows in the file, including REQ-ORD-02, are unchanged. [REQ-CXL-01]
6. The diff changes no source or test files under `orders-api/src/`. The only other change allowed is ticking task 2's checkbox in `.specs/features/ord-152-duplicate-order-cancelled-r3/tasks.md`. [REQ-CXL-01]
7. The orchestrator's Gates (`python3 .specs/kit/scripts/gates.py`) pass on the finished task. [REQ-CXL-01]
