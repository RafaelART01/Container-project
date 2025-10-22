package org.vsu;

import org.vsu.Container;

public class Main {
    public static void main(String[] args) {
        Container<String> c = new Container<>();
        c.add("First");
        c.add("Second");
        System.out.println("Size: " + c.size());
        System.out.println("Element 0: " + c.get(0));
    }
}