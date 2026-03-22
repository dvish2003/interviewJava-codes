package org.example;

public class immutable {
    public static void main(String[] args) {
        String name = "Vishan";
        System.out.println(name);

        name = name.concat("Luci");
        System.out.println(name);
    }
}
