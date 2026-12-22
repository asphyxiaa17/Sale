package org.example;

import org.example.entity.Order;
import org.example.service.OrderParser;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class OrderParserTest {
    @Test
    void parsingToObject() {
        OrderParser parsingOrder = new OrderParser();
        List<String> stringList = List.of("2021-02-09T16:00:22|Industrial|8800", "2021-02-09T08:42:59|Power Engineer|17480");
        List<Order> expected = List.of(new Order(LocalDateTime.parse("2021-02-09T16:00:22"), "Industrial", new BigDecimal(8800)), new Order(LocalDateTime.parse("2021-02-09T08:42:59"), "Power Engineer", new BigDecimal(17480)));
        List<Order> result = parsingOrder.parsing(stringList);
        assertEquals(expected, result);
    }

    @Test
    void parsingIllegalArgumentException() {
        OrderParser parsingOrder = new OrderParser();
        List<String> stringList = List.of("2021-02-09T16:00:22|Industrial", "2021-02-09T08:42:59|Power Engineer|17480");
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> parsingOrder.parsing(stringList));
        assertEquals("Некорректный формат файла: Недостаточно строк " + stringList.get(0), e.getMessage());
    }
}

