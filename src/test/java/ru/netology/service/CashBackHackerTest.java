package ru.netology.service;

import org.testng.annotations.Test;
import org.testng.Assert;

public class CashBackHackerTest {

    @Test
    public void shouldReturn100WhenAmountIs900() {
        CashBackHackerService service = new CashBackHackerService();
        int amount = 900;

        int actual = service.remain(amount);
        int expected = 100;

        Assert.assertEquals(actual, expected);
    }

    @Test
    public void shouldReturn0WhenAmountIs1000() {
        CashBackHackerService service = new CashBackHackerService();
        int amount = 1000;

        int actual = service.remain(amount);
        int expected = 0;

        Assert.assertEquals(actual, expected);
    }

    @Test
    public void shouldReturn900WhenAmountIs1100() {
        CashBackHackerService service = new CashBackHackerService();
        int amount = 1100;

        int actual = service.remain(amount);
        int expected = 900;

        Assert.assertEquals(actual, expected);
    }

    @Test
    public void shouldReturn0WhenAmountIs2000() {
        CashBackHackerService service = new CashBackHackerService();
        int amount = 2000;

        int actual = service.remain(amount);
        int expected = 0;

        Assert.assertEquals(actual, expected);
    }

    @Test
    public void shouldReturn999WhenAmountIs1() {
        CashBackHackerService service = new CashBackHackerService();
        int amount = 1;

        int actual = service.remain(amount);
        int expected = 999;

        Assert.assertEquals(actual, expected);
    }

    // Тест, который выявит ошибку в сервисе
    @Test
    public void shouldReturn0WhenAmountIs0() {
        CashBackHackerService service = new CashBackHackerService();
        int amount = 0;

        int actual = service.remain(amount);
        int expected = 0;

        Assert.assertEquals(actual, expected);
    }
}