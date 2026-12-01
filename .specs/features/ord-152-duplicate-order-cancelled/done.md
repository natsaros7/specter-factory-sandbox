# Pass list: Task 2, spec sync of `domains/orders-api/requirements.md` (REQ-ORD-01 note) [REQ-CXL-01]

1. The diff changes `.specs/domains/orders-api/requirements.md` and adds a note attached to the REQ-ORD-01 entry, either in its row or in a note directly linked to it. [REQ-CXL-01]
2. The note says that cancelling an order that is already `CANCELLED` returns the order unchanged and publishes no `OrderCancelled` event. [REQ-CXL-01]
3. The note links back to the source by citing `[REQ-CXL-01]` and/or the feature `ord-152-duplicate-order-cancelled` / ORD-152. [REQ-CXL-01]
4. The note does not claim anything the spec puts out of scope or leaves open. It says nothing about:
   - rejecting a repeated cancel with 409 or any other change to the response contract;
   - concurrent first cancels being deduplicated. [REQ-CXL-01]
5. The note keeps the existing wording of REQ-ORD-01 and does not contradict it. The ID of REQ-ORD-01, the other REQ rows in the file (including REQ-ORD-02) and their acceptance entries are unchanged. No REQ ID is added, renumbered or removed. [REQ-CXL-01]
6. The diff touches only `.specs/domains/orders-api/requirements.md`, plus marking task 2 `[x]` in `.specs/features/ord-152-duplicate-order-cancelled/tasks.md` if the run's convention expects it. There are no changes under `orders-api/src/`, no test changes and no other spec or steering files. [REQ-CXL-01]
7. The Gates run by the orchestrator pass on the resulting tree. [REQ-CXL-01]
