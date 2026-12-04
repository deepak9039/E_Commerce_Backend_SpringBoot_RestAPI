package com.store.e_commerce_app.dto;

public class YearlyRevenueRequestDTO {

    private Integer year;
    private String currency;

    public YearlyRevenueRequestDTO() {}

    public YearlyRevenueRequestDTO(Integer year, String currency) {
        this.year = year;
        this.currency = currency;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }
}
