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

        System.out.println(standardPrint.toPrint(10));
        System.out.println(economyPrint.toPrint(10));
        System.out.println(premiumPrint.toPrint(10));
    }
}
