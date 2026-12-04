package org.example;

import org.example.entity.Order;
import org.example.service.PromotionManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PromotionManagerTest {
    private Order orderOne;
    private Order orderTwo;

    @CsvSource({
            "50, 5, 100, 500.0",
            "0, 5, 100, 1000",
            "-5, 5, 100, 1000",
            "50, 55, 100, 1000"
    })
    @ParameterizedTest
    void discountTest(
            BigDecimal promoSize,
            BigDecimal promoStep,
            BigDecimal offerPrice,
            BigDecimal expectedPrice
    ) {
        orderOne = new Order(LocalDateTime.parse("2021-02-09T16:00:22"), "Industrial", new BigDecimal(10));
        PromotionManager manager = new PromotionManager(List.of(orderOne), promoSize, promoStep, offerPrice);
        manager.discount();
        assertEquals(expectedPrice, orderOne.getFinalPrice());
    }
}


