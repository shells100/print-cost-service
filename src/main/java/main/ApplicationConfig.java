package main;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import java.math.BigDecimal;

@Configuration
@ComponentScan("main")
public class ApplicationConfig {
    @Bean("Standard")
    @Primary
    public Print standardPrint() {
        Print p = new Print("Standard", new BigDecimal("8"));
        return p;
    }

    @Bean("Economy")
    public Print economyPrint() {
        Print p = new Print("Economy", new BigDecimal("5"));
        return p;
    }

    @Bean("Premium")
    public Print premiumPrint() {
        Print p = new Print("Premium", new BigDecimal("15"));
        return p;
    }
}
