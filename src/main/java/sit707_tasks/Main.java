package sit707_tasks;

import java.util.Random;

public class Main {

    public static void main(String[] args) {

        // January max boundary
        System.out.println("January max: increment should go to February.");
        DateUtil date = new DateUtil(31, 1, 2024);
        System.out.println("Before: " + date);
        date.increment();
        System.out.println("After: " + date);

        System.out.println("\nJanuary max: decrement should be 30 January.");
        date = new DateUtil(31, 1, 2024);
        System.out.println("Before: " + date);
        date.decrement();
        System.out.println("After: " + date);

        // January random day
        System.out.println("\nRandom day in January: increment by 1 day.");
        int randomDay = 1 + new Random().nextInt(31);
        date = new DateUtil(randomDay, 1, 2024);
        System.out.println("Before: " + date);
        date.increment();
        System.out.println("After: " + date);

        // January minimum boundary
        System.out.println("\nJanuary min: increment should be 2 January.");
        date = new DateUtil(1, 1, 2024);
        System.out.println("Before: " + date);
        date.increment();
        System.out.println("After: " + date);

        System.out.println("\nJanuary min: decrement should be 31 December previous year.");
        date = new DateUtil(1, 1, 2024);
        System.out.println("Before: " + date);
        date.decrement();
        System.out.println("After: " + date);
    }
}