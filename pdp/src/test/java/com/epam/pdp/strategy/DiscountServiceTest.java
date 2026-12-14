package com.epam.pdp.strategy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DiscountServiceTest {

    @Test
    void shouldApplyRegularDiscount() {
        DiscountService service =
                new DiscountService(new RegularDiscount());

        assertEquals(950.0, service.calculateFinalPrice(1000), 0.001);
    }

    @Test
    void shouldApplyPremiumDiscount() {
        DiscountService service =
                new DiscountService(new PremiumDiscount());

        assertEquals(850.0, service.calculateFinalPrice(1000), 0.001);
    }

    @Test
    void shouldApplyFestivalDiscount() {
        DiscountService service =
                new DiscountService(new FestiveDiscount());

        assertEquals(750.0, service.calculateFinalPrice(1000), 0.001);
    }

    @Test
    void shouldAllowChangingStrategyAtRuntime() {
        DiscountService service =
                new DiscountService(new RegularDiscount());

        assertEquals(950.0, service.calculateFinalPrice(1000), 0.001);

        service.setDiscountStrategy(new PremiumDiscount());

        assertEquals(850.0, service.calculateFinalPrice(1000), 0.001);
    }

    @Test
    void shouldRejectNegativeAmount() {
        DiscountService service =
                new DiscountService(new RegularDiscount());

        assertThrows(
                IllegalArgumentException.class,
                () -> service.calculateFinalPrice(-100)
        );
    }
}
