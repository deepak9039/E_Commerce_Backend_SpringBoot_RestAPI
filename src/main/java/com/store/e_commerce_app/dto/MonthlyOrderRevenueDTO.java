package com.store.e_commerce_app.dto;

public class MonthlyOrderRevenueDTO {

    private String month;
    private Double revenue;
    private Long orders;

    public MonthlyOrderRevenueDTO() {}

    public MonthlyOrderRevenueDTO(String month, Double revenue, Long orders) {
        this.month = month;
        this.revenue = revenue;
        this.orders = orders;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public Double getRevenue() {
        return revenue;
    }

    public void setRevenue(Double revenue) {
        this.revenue = revenue;
    }

    public Long getOrders() {
        return orders;
    }

    public void setOrders(Long orders) {
        this.orders = orders;
    }
}
