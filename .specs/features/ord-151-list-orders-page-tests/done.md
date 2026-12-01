# Pass list: ORD-151 Task 1

Task: Add the empty-page test to `OrderControllerIT` and `OrderServiceTest` for the page-size cap; main code unchanged — [REQ-LST-01] [REQ-LST-02] [REQ-LST-03]

1. The diff changes only files under `*/src/test/*`. Specifically: `orders-api/src/test/java/com/acme/shop/orders/order/rest/OrderControllerIT.java` (modified) and `orders-api/src/test/java/com/acme/shop/orders/order/OrderServiceTest.java` (new). No file under `*/src/main/*`, no build file and no resource outside `src/test` is touched. [REQ-LST-03]
2. The existing tests in `OrderControllerIT`, including the list test (page 0, size 5), are neither removed nor weakened. The change only adds to that file. [REQ-LST-03]
3. `OrderControllerIT` contains a test method named exactly `should_returnEmptyList_when_pageIsPastTheLastOrder`. [REQ-LST-01]
4. That test calls `GET /api/v1/orders` with a `page` far beyond anything the shared-context tests could place (e.g. `page=10000`) and a valid `size` (e.g. `size=20`). [REQ-LST-01]
5. That test asserts HTTP status `200` and that the response body `$` is a JSON array that is **empty** (e.g. `jsonPath("$").isArray()` plus `hasSize(0)`/`isEmpty()`). An assertion that only checks status, or only checks "is an array", does not satisfy this check. [REQ-LST-01]
6. `OrderServiceTest` exists at `orders-api/src/test/java/com/acme/shop/orders/order/OrderServiceTest.java`. It is a plain unit test with no Spring context: no `@SpringBootTest`, `@WebMvcTest`, `@DataJpaTest` or `@ExtendWith(SpringExtension.class)`. It builds `OrderService` directly, with a Mockito mock of `OrderRepository`, a fixed `Clock` and a mock `ApplicationEventPublisher`. [REQ-LST-02]
7. In `OrderServiceTest`, `findAll(Pageable)` on the mock repository is stubbed to return an empty page (e.g. `Page.empty()`). The `Pageable` actually passed to the repository is captured, e.g. with `ArgumentCaptor<Pageable>` or `verify(...).findAll(argThat(...))`. [REQ-LST-02]
8. `OrderServiceTest` contains a test method named exactly `should_capPageSizeAtMaximum_when_sizeIsAboveIt`. It calls `list(0, size)` for **both** `size = 101` and `size = 500`, and for each asserts that the captured `Pageable.getPageSize()` **equals** `100`. Exact equality is required; `<= 100` is not enough. [REQ-LST-02]
9. `OrderServiceTest` contains a test method named exactly `should_keepPageSize_when_sizeIsAtMaximum`. It calls `list(0, 100)` and asserts that the captured `Pageable.getPageSize()` equals exactly `100`. [REQ-LST-02]
10. The new tests use no `Thread.sleep`, and every new test method follows the `should_doX_when_Y` naming convention. [REQ-LST-01] [REQ-LST-02]
11. The orchestrator's Gates (`python3 .specs/kit/scripts/gates.py`) pass with main code unchanged. That covers compilation, the new tests in `OrderControllerIT` and `OrderServiceTest`, and `CodingRulesTest`. [REQ-LST-01] [REQ-LST-02] [REQ-LST-03]
