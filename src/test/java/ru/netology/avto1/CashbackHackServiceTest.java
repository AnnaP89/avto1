package ru.netology.avto1;

import org.testng.annotations.Test;

import static org.testng.Assert.*;
import static org.testng.AssertJUnit.assertEquals;

public class CashbackHackServiceTest {

@Test
public void testRemainWhenAmount1000() {
    int amount = 1000;
    int expected = 0;

    CashbackHackService service = new CashbackHackService();
    int actual = service.remain(amount);

    assertEquals(expected, actual);
}

@Test
public void testRemainWhenAmount1() {
    int amount = 1;
    int expected = 999;

    CashbackHackService service = new CashbackHackService();
    int actual = service.remain(amount);

    assertEquals(expected, actual);
}

@Test
public void testRemainWhenAmount1900() {
    int amount = 1900;
    int expected = 100;

    CashbackHackService service = new CashbackHackService();
    int actual = service.remain(amount);

    assertEquals(expected, actual);
}
}