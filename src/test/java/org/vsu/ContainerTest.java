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

    @Test
    void TestGetOutOfBounds(){
        Container<Integer> c = new Container<>();
        c.add(1);
        assertThrows(IndexOutOfBoundsException.class, ()->c.get(1));
        assertThrows(IndexOutOfBoundsException.class, ()->c.get(-1));
    }

    @Test
    void TestRemoveOutOfBounds(){
        Container<Integer> c = new Container<>();
        c.add(1);
        assertThrows(IndexOutOfBoundsException.class, ()->c.remove(5));
        assertThrows(IndexOutOfBoundsException.class, ()->c.remove(-1));
    }

    @Test
    void TestResize(){
        Container<Integer> c = new Container<>();
        for (int i = 0; i < 15; i++){
            c.add(i);
        }
        assertEquals(15, c.size());
        assertEquals(14, c.get(14));
    }

    @Test
    void TestToString(){
        Container<Integer> c = new Container<>();
        assertEquals("[]", c.toString());

        c.add(10);
        c.add(20);
        assertEquals("[10, 20]", c.toString());

        c.remove(0);
        assertEquals("[20]", c.toString());
    }
}
