package com.store.e_commerce_app.dto;

import java.util.List;

public class MonthlyOrderRevenueSummaryDTO {

    private int year;
    private List<MonthlyOrderRevenueDTO> ordersData;

    public MonthlyOrderRevenueSummaryDTO() {}

    public MonthlyOrderRevenueSummaryDTO(int year, List<MonthlyOrderRevenueDTO> ordersData) {
        this.year = year;
        this.ordersData = ordersData;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public List<MonthlyOrderRevenueDTO> getOrdersData() {
        return ordersData;
    }

    public void setOrdersData(List<MonthlyOrderRevenueDTO> ordersData) {
        this.ordersData = ordersData;
    }
}
