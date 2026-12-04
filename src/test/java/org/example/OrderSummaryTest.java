package org.example;

import org.example.entity.Order;
import org.example.service.OrderSummary;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class OrderSummaryTest {
    @TempDir
    Path finalDirectory;
    private Order orderOne;
    private Order orderTwo;

    @Test
    void creatingFileWithFinalPriceForTheShop() throws IOException {
        Path path = finalDirectory.resolve("summary.txt");
        orderOne = new Order(LocalDateTime.parse("2021-02-09T16:00:22"), "Industrial", new BigDecimal(10));
        orderTwo = new Order(LocalDateTime.parse("2021-02-09T08:42:59"), "Industrial", new BigDecimal(10));
        List<Order> orderDate = List.of(orderOne, orderTwo);
        OrderSummary summaru = new OrderSummary(path);
        orderOne.setFinalPrice(new BigDecimal(100));
        orderTwo.setFinalPrice(new BigDecimal("100"));
        summaru.storeOrderLine(orderDate);
        String result = Files.readString(path);
        String expected = "Industrial - 200";
        assertEquals(expected, expected);
    }

    @Test
    void inCorrectFileName() {
        Path path = finalDirectory.resolve("missing").resolve("missing");
        OrderSummary summary = new OrderSummary(path);
        RuntimeException e = assertThrows(RuntimeException.class, () -> summary.storeOrderLine(List.of()));
        assertInstanceOf(IOException.class, e.getCause());
    }
}

