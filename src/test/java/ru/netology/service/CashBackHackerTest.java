package ru.netology.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CashBackHackerTest {
    private CashBackHackerService service;

    @BeforeEach
    void setUp() {
        service = new CashBackHackerService();
    }

    @Test
//    @DisplayName("Should return 100 when amount is 900")
    void shouldReturn100WhenAmountIs900() {
        // arrange
        int amount = 900;
        int expected = 100;

        // act
        int actual = service.remain(amount);

        // assert
        assertEquals(expected, actual);
    }
}