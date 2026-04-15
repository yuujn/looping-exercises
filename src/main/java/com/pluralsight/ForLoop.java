package com.pluralsight;

public class ForLoop {
    public static void main(String[] args) throws InterruptedException {
        for (int i = 0; i < 10; i++) {
            int x = 10 - i;
            System.out.printf("%d...%n", x);
            Thread.sleep(1000);
        }
        System.out.println("Launch!");
    }
}
