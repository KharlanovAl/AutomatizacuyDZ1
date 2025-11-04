package ru.netology.service;

import org.junit.Test;
import org.junit.Assert;

public class CashbackHackServiceTest {

    @Test
    public void shouldReturnZeroWhenAmountIsMultipleOfThousand() {
        CashbackHackerService service = new CashbackHackerService();
        int amount = 1000;

        int actual = service.remain(amount);
        int expected = 0;

        Assert.assertEquals(expected, actual);
    }

    @Test
    public void shouldReturnCorrectRemainderWhenAmountLessThanThousand() {
        CashbackHackerService service = new CashbackHackerService();
        int amount = 900;

        int actual = service.remain(amount);
        int expected = 100;

        Assert.assertEquals(expected, actual);
    }

    @Test
    public void shouldReturnCorrectRemainderWhenAmountMoreThanThousand() {
        CashbackHackerService service = new CashbackHackerService();
        int amount = 1500;

        int actual = service.remain(amount);
        int expected = 500;

        Assert.assertEquals(expected, actual);
    }

    @Test
    public void shouldReturnCorrectRemainderWhenAmountIsZero() {
        CashbackHackerService service = new CashbackHackerService();
        int amount = 0;

        int actual = service.remain(amount);
        int expected = 1000;

        Assert.assertEquals(expected, actual);
    }

    @Test
    public void shouldReturnCorrectRemainderWhenAmountIsOne() {
        CashbackHackerService service = new CashbackHackerService();
        int amount = 1;

        int actual = service.remain(amount);
        int expected = 999;

        Assert.assertEquals(expected, actual);
    }

    @Test
    public void shouldReturnCorrectRemainderWhenAmountIs999() {
        CashbackHackerService service = new CashbackHackerService();
        int amount = 999;

        int actual = service.remain(amount);
        int expected = 1;

        Assert.assertEquals(expected, actual);
    }

    @Test
    public void shouldReturnZeroWhenAmountIsTwoThousand() {
        CashbackHackerService service = new CashbackHackerService();
        int amount = 2000;

        int actual = service.remain(amount);
        int expected = 0;

        Assert.assertEquals(expected, actual);
    }

    @Test
    public void shouldReturnCorrectRemainderWhenAmountIs1999() {
        CashbackHackerService service = new CashbackHackerService();
        int amount = 1999;

        int actual = service.remain(amount);
        int expected = 1;

        Assert.assertEquals(expected, actual);
    }
}