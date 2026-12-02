# Pass list: ORD-151 Task 1

1. [REQ-LST-01] `orders-api/src/test/java/com/acme/shop/orders/order/rest/OrderControllerIT.java` gets a new test method named exactly `should_returnEmptyList_when_pageIsPastTheLastOrder`.
2. [REQ-LST-01] That test calls `GET /api/v1/orders` with a page far past any order the shared-context tests could place (e.g. `page=10000`), so the result does not depend on test order. It also passes a valid `size` (≥ 1).
3. [REQ-LST-01] That test checks status `200` and checks that the body (`$`) is an empty JSON array. A check for the array type or for length 0 is enough; checking only the status is not.
4. [REQ-LST-02] A new file `orders-api/src/test/java/com/acme/shop/orders/order/OrderServiceTest.java` is added. It is a plain unit test with no Spring context: no `@SpringBootTest`, `@WebMvcTest` or `@ExtendWith(SpringExtension.class)`.
5. [REQ-LST-02] `OrderServiceTest` uses a Mockito mock of `OrderRepository` and stubs `findAll(Pageable)` to return `Page.empty()`. It builds `OrderService` through its existing constructor, with a fixed `Clock` and a mock `ApplicationEventPublisher`.
6. [REQ-LST-02] A test named `should_capPageSizeAtMaximum_when_sizeIsAboveIt` calls `list(0, 101)` and `list(0, 500)`. For each call it captures the `Pageable` given to `findAll` (e.g. with `ArgumentCaptor`) and checks that `getPageSize()` equals exactly `100`. Checks like `<= 100` do not count.
7. [REQ-LST-02] A test named `should_keepPageSize_when_sizeIsAtMaximum` calls `list(0, 100)`, captures the `Pageable` and checks that `getPageSize()` equals exactly `100`.
8. [REQ-LST-02] The page-size checks use literal expected values (`100`), not `OrderService.MAX_PAGE_SIZE`, so a change to the constant fails the build.
9. [REQ-LST-03] The diff touches only `orders-api/src/test/java/com/acme/shop/orders/order/rest/OrderControllerIT.java` and `orders-api/src/test/java/com/acme/shop/orders/order/OrderServiceTest.java`. No file outside `*/src/test/*` changes, including `OrderService.java`, `OrderController.java` and the build files.
10. [REQ-LST-03] The test suite in the Gates passes with the new tests in it. `CodingRulesTest` also passes: new test names follow `should_doX_when_Y` and there is no `Thread.sleep`.
11. [REQ-LST-01] [REQ-LST-03] The existing list test in `OrderControllerIT` (page 0, size 5) stays and is unchanged.
