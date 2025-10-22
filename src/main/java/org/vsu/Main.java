package org.vsu;

import org.vsu.Container;

public class Main {
    public static void main(String[] args) {
        Container<String> c = new Container<>();
        c.add("First");
        c.add("Second");
        c.add("Third");
        System.out.println("Size before removing: " + c.size());
        System.out.println("Container before removing: " + c);
        String removed = c.remove(1);
        System.out.println("Removed: " + removed);
        System.out.println("Container after removing: " + c);
    }
}