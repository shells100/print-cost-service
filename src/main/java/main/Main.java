package main;

import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;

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

        Map<Print, Boolean> map = Map.of(
                new Print("Student", new BigDecimal("3")), true,
                new Print("Business", new BigDecimal("12")), true,
                new Print("Express", new BigDecimal("20")), false,
                new Print("Night", new BigDecimal("4")), true
        );
        Set<Map.Entry<Print, Boolean>> set = map.entrySet();

        for (Map.Entry<Print, Boolean> entry : set) {
            if (entry.getValue()) {
                context.registerBean(entry.getKey().getTitle(),
                        Print.class,
                        entry::getKey);
            }
        }

        Print studentPrint = context.getBean("Student", Print.class);
        Print businessPrint = context.getBean("Business", Print.class);
        Print nightPrint = context.getBean("Night", Print.class);

        try {
            Print expressPrint = context.getBean("Express", Print.class);
        } catch (NoSuchBeanDefinitionException e) {
            System.out.println("Express отсутствует в context");
        }

        System.out.println(console.printToConsole(
                studentPrint.getTitle(), 10, studentPrint.toPrint(10)));
        System.out.println(console.printToConsole(
                businessPrint.getTitle(), 10, businessPrint.toPrint(10)));
        System.out.println(console.printToConsole(
                nightPrint.getTitle(), 10, nightPrint.toPrint(10)));
        context.close();
    }
}
