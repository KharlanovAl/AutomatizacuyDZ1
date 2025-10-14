package ru.netology.service;

import org.junit.Assert;
import org.junit.Test;

public class CashBackHackerServiceTestngTest {
    private CashBackHackerServiceTestng service = new CashBackHackerServiceTestng();

    @Test
    public void shouldReturn0WhenAmountIs0() {
        int actual = service.remain(0);
        Assert.assertEquals(0, actual);
    }

    @Test
    public void shouldReturn0WhenAmountIs1000() {
        int actual = service.remain(1000);
        Assert.assertEquals(0, actual);
    }

    @Test
    public void shouldReturn0WhenAmountIs2000() {
        int actual = service.remain(2000);
        Assert.assertEquals(0, actual);
    }

    @Test
    public void shouldReturn500WhenAmountIs500() {
        int actual = service.remain(500);
        Assert.assertEquals(500, actual);
    }

    @Test
    public void shouldReturn100WhenAmountIs1900() {
        int actual = service.remain(1900);
        Assert.assertEquals(100, actual);
    }

    @Test
    public void shouldReturn999WhenAmountIs1() {
        int actual = service.remain(1);
        Assert.assertEquals(999, actual);
    }
}

