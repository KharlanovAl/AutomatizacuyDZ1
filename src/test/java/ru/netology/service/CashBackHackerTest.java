//package ru.netology.service;
//
//import org.testng.annotations.Test;
//import org.testng.Assert;
//
////public class CashBackHackerTest {
////
////    @Test
////    public void shouldReturn100WhenAmountIs900() {
////        CashBackHackerService service = new CashBackHackerService();
////        int amount = 900;
////
////        int actual = service.remain(amount);
////        int expected = 100;
////
////        Assert.assertEquals(actual, expected);
////    }
////
////    @Test
////    public void shouldReturn0WhenAmountIs1000() {
////        CashBackHackerService service = new CashBackHackerService();
////        int amount = 1000;
////
////        int actual = service.remain(amount);
////        int expected = 0;
////
////        Assert.assertEquals(actual, expected);
////    }
////
////    @Test
////    public void shouldReturn900WhenAmountIs1100() {
////        CashBackHackerService service = new CashBackHackerService();
////        int amount = 1100;
////
////        int actual = service.remain(amount);
////        int expected = 900;
////
////        Assert.assertEquals(actual, expected);
////    }
////
////    @Test
////    public void shouldReturn0WhenAmountIs2000() {
////        CashBackHackerService service = new CashBackHackerService();
////        int amount = 2000;
////
////        int actual = service.remain(amount);
////        int expected = 0;
////
////        Assert.assertEquals(actual, expected);
////    }
////
////    @Test
////    public void shouldReturn999WhenAmountIs1() {
////        CashBackHackerService service = new CashBackHackerService();
////        int amount = 1;
////
////        int actual = service.remain(amount);
////        int expected = 999;
////
////        Assert.assertEquals(actual, expected);
////    }
////
////    // Тест, который выявит ошибку в сервисе
////    @Test
////    public void shouldReturn0WhenAmountIs0() {
////        CashBackHackerService service = new CashBackHackerService();
////        int amount = 0;
////
////        int actual = service.remain(amount);
////        int expected = 0;
////
////        Assert.assertEquals(actual, expected);
////    }
////}
//import org.testng.annotations.Test;
//import org.testng.annotations.BeforeMethod;
//import org.testng.Assert;
//
//public class CashBackHackerTest {
//
//    private CashBackHackerService service;
//
//    @BeforeMethod
//    public void setUp() {
//        service = new CashBackHackerService();
//    }
//
//    @Test
//    public void shouldReturn100WhenAmountIs900() {
//        int actual = service.remain(900);
//        int expected = 100;
//        Assert.assertEquals(actual, expected);
//    }
//
//    @Test
//    public void shouldReturn0WhenAmountIs0() {
//        int actual = service.remain(0);
//        int expected = 0;
//        Assert.assertEquals(actual, expected);
//    }
//
//    @Test
//    public void shouldReturn0WhenAmountIs1000() {
//        int actual = service.remain(1000);
//        int expected = 0;
//        Assert.assertEquals(actual, expected);
//    }
//
//    @Test
//    public void shouldReturn900WhenAmountIs1100() {
//        int actual = service.remain(1100);
//        int expected = 900;
//        Assert.assertEquals(actual, expected);
//    }
//
//    @Test
//    public void shouldReturn0WhenAmountIs2000() {
//        int actual = service.remain(2000);
//        int expected = 0;
//        Assert.assertEquals(actual, expected);
//    }
//
//    @Test
//    public void shouldReturn999WhenAmountIs1() {
//        int actual = service.remain(1);
//        int expected = 999;
//        Assert.assertEquals(actual, expected);
//    }
//
//    @Test(expectedExceptions = IllegalArgumentException.class)
//    public void shouldThrowExceptionForNegativeAmount() {
//        service.remain(-100);
//    }
//}