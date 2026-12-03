package main;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class Console {
    @PostConstruct
    public void initializeComponent() {
        System.out.println("Компонент вывода инициализирован");
    }

    @PreDestroy
    public void consoleShutdown() {
        System.out.println("Компонент вывода завершил работу");
    }

    public String printToConsole(String title, int page, BigDecimal total) {
        return title + " страниц: " + page + " стоимость: " + total;
    }
}
