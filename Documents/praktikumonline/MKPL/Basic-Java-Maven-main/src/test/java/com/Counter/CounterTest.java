package com.Counter;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

import com.counter.Counter;

public class CounterTest {

    @Test
    public void testReset() {

        Counter c = new Counter();

        for (int i = 0; i < 10; i++) {
            c.increment();
        }

        c.reset();

        assertEquals(0, c.getCount());
    }

    @Test
    public void testIncrement() {

        Counter c = new Counter();

        for (int i = 1; i < 10; i++) {
            c.increment();
            assertEquals(i, c.getCount());
        }
    }

    @Test
    public void testDecrement() {

        Counter c = new Counter();

        for (int i = 1; i < 10; i++) {
            c.decrement();
            assertEquals(i * -1, c.getCount());
        }
    }
}