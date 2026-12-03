package main;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class ApplicationConfig {
    @Bean
    public Print standardPrint() {
        Print p = new Print("Standard", new BigDecimal("8"));
        return p;
    }
}
