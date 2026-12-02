package com.acme.shop.orders.order;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.acme.shop.orders.order.internal.OrderEntity;
import com.acme.shop.orders.order.internal.OrderRepository;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

class OrderServiceTest {

    private final OrderRepository repository = mock(OrderRepository.class);
    private final OrderService service = new OrderService(
            repository,
            mock(ApplicationEventPublisher.class),
            Clock.fixed(Instant.parse("2026-11-01T10:00:00Z"), ZoneOffset.UTC),
            new CurrencyPolicy());

    private int queriedPageSize(final int requestedSize) {
        when(repository.findAll(any(Pageable.class))).thenReturn(Page.<OrderEntity>empty());
        service.list(0, requestedSize);
        final ArgumentCaptor<Pageable> captor = ArgumentCaptor.forClass(Pageable.class);
        verify(repository).findAll(captor.capture());
        return captor.getValue().getPageSize();
    }

    @Test
    void should_capPageSizeAtMaximum_when_sizeIsAboveIt() {
        assertThat(queriedPageSize(101)).isEqualTo(100);
        final OrderServiceTest second = new OrderServiceTest();
        assertThat(second.queriedPageSize(500)).isEqualTo(100);
    }

    @Test
    void should_keepPageSize_when_sizeIsAtMaximum() {
        assertThat(queriedPageSize(100)).isEqualTo(100);
    }
}
