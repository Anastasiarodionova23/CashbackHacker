package ru.netology.service;

import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class CashbackHackServiceTest {

    private final CashbackHackService service = new CashbackHackService();

    @Test
    public void shouldReturn100WhenAmountIs900() {
        int amount = 900;
        int expected = 100;
        int actual = service.remain(amount);
        assertEquals(actual, expected, "При сумме 900 должен вернуть 100");
    }

    @Test
    public void shouldReturn0WhenAmountIs1000() {
        int amount = 1000;
        int expected = 0;
        int actual = service.remain(amount);
        assertEquals(actual, expected, "При сумме 1000 должен вернуть 0");
    }

    @Test
    public void shouldReturn900WhenAmountIs100() {
        int amount = 100;
        int expected = 900;
        int actual = service.remain(amount);
        assertEquals(actual, expected, "При сумме 100 должен вернуть 900");
    }

    @Test
    public void shouldReturn0WhenAmountIs0() {
        int amount = 0;
        int expected = 0;
        int actual = service.remain(amount);
        assertEquals(actual, expected, "При сумме 0 должен вернуть 0"); // УПАДЁТ!
    }
}