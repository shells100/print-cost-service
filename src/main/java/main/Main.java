package main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ApplicationConfig.class);
        Print standardPrint = context.getBean(Print.class);
        System.out.println(standardPrint.toPrint(1));
        System.out.println(standardPrint.toPrint(5));
        System.out.println(standardPrint.toPrint(25));
        System.out.println(standardPrint.toPrint(0));
        System.out.println(standardPrint.toPrint(-5));
    }
}
