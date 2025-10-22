package org.vsu;

import org.junit.jupiter.api.Test;

import org.vsu.Container;

import static org.junit.jupiter.api.Assertions.*;

public class ContainerTest {
    @Test
    void TestAddAndGet(){
        Container<Integer> c = new Container<>();
        c.add(100);
        c.add(200);
        assertEquals(2, c.size());
        assertEquals(100, c.get(0));
        assertEquals(200, c.get(1));
    }

    @Test
    void TestRemove(){
        Container<String> c = new Container<>();
        c.add("First");
        c.add("Second");
        String removed = c.remove(0);
        assertEquals("First", removed);
        assertEquals(1, c.size());
        assertEquals("Second", c.get(0));
    }
}
