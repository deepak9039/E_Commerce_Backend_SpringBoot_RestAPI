package com.store.e_commerce_app.dto;

import java.util.List;

public class YearlyRevenueSummaryDTO {

    private int year;
    private String currency;
    private Double totalRevenue;
    private List<MonthlyRevenueDTO> monthlyRevenue;

    public YearlyRevenueSummaryDTO() {}

    public YearlyRevenueSummaryDTO(int year, String currency, Double totalRevenue, List<MonthlyRevenueDTO> monthlyRevenue) {
        this.year = year;
        this.currency = currency;
        this.totalRevenue = totalRevenue;
        this.monthlyRevenue = monthlyRevenue;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public Double getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(Double totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public List<MonthlyRevenueDTO> getMonthlyRevenue() {
        return monthlyRevenue;
    }

    public void setMonthlyRevenue(List<MonthlyRevenueDTO> monthlyRevenue) {
        this.monthlyRevenue = monthlyRevenue;
    }
}
