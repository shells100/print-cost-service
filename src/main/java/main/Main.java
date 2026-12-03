package main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ApplicationConfig.class);
        Print standardPrint = context.getBean(Print.class);
        Print economyPrint = context.getBean("Economy", Print.class);
        Print premiumPrint = context.getBean("Premium", Print.class);

        System.out.println(standardPrint.toPrint(1));
        System.out.println(standardPrint.toPrint(5));
        System.out.println(standardPrint.toPrint(25));

        try {
            System.out.println(standardPrint.toPrint(0));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            System.out.println(standardPrint.toPrint(-5));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        Console console = context.getBean(Console.class);
        System.out.println(console.printToConsole(
                standardPrint.getTitle(), 10, standardPrint.toPrint(10)));
        System.out.println(console.printToConsole(
                economyPrint.getTitle(), 10, economyPrint.toPrint(10)));
        System.out.println(console.printToConsole(
                premiumPrint.getTitle(), 10, premiumPrint.toPrint(10)));
        context.close();
    }
}
