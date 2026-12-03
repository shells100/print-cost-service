package main;

import java.math.BigDecimal;

public class Print {
    private final String title;
    private final BigDecimal pricePerPage;

    public Print(String title, BigDecimal pricePerPage) {
        this.title = title;
        this.pricePerPage = pricePerPage;
    }

    public BigDecimal toPrint(int pageAmount) {
        if (pageAmount <= 0) {
            throw new IllegalArgumentException("Ошибка");
        }

        return pricePerPage.multiply(new BigDecimal(pageAmount));
    }

    public String getTitle() {
        return this.title;
    }
}
