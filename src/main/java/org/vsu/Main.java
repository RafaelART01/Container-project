package org.vsu;

import org.vsu.Container;

public class Main {
    public static void main(String[] args) {
        Container<String> c = new Container<>();
        c.add("First");
        c.add("Second");
        c.add("Third");
        System.out.println("Size before removing: " + c.size());
        String removed = c.remove(1);
        System.out.println("Removed: " + removed);
        System.out.println("First element after removing: " + c.get(1));
    }
}