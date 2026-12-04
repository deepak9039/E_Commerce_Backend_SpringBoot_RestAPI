package com.store.e_commerce_app.service;

import com.store.e_commerce_app.dto.MonthlyOrderRevenueDTO;
import com.store.e_commerce_app.dto.MonthlyOrderRevenueSummaryDTO;
import com.store.e_commerce_app.dto.MonthlyRevenueDTO;
import com.store.e_commerce_app.dto.TopProductSalesDTO;
import com.store.e_commerce_app.dto.TotalRevenueDTO;
import com.store.e_commerce_app.dto.YearlyRevenueSummaryDTO;
import com.store.e_commerce_app.entities.ProductOrder;
import com.store.e_commerce_app.repositories.ProductOrderRepository;
import com.store.e_commerce_app.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@Service
public class AdminMetricsService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductOrderRepository productOrderRepository;

    // Total products in system
    public long totalProducts() {
        return productRepository.count();
    }

    // Products for owner
    public long productCountForOwner(Long ownerId) {
        return productRepository.countByOwner_UserId(ownerId);
    }

    // Total orders in system
    public long totalOrders() {
        return productOrderRepository.count();
    }

    // Orders count for owner
    public long ordersCountForOwner(Long ownerId) {
        return productOrderRepository.findByProductOwnerId(ownerId).size();
    }

    // Total revenue for delivered orders in system
    public double totalRevenue() {
        TotalRevenueDTO dto = productOrderRepository.getTotalRevenue();
        return dto != null && dto.getTotalRevenue() != null ? dto.getTotalRevenue() : 0.0;
    }

    // Revenue for owner: sum price*quantity for DELIVERED orders where product.owner = ownerId
    public double revenueForOwner(Long ownerId) {
        double total = 0.0;
        var orders = productOrderRepository.findByProductOwnerId(ownerId);
        if (orders == null || orders.isEmpty()) return 0.0;
        for (var po : orders) {
            String status = po.getStatus();
            if (status != null && status.equalsIgnoreCase("DELIVERED")) {
                Double price = po.getPrice();
                Integer qty = po.getQuantity();
                if (price != null && qty != null) {
                    total += price.doubleValue() * qty.doubleValue();
                }
            }
        }
        return total;
    }

    public double totalDeliveredRevenueForOwner(Long ownerId) {
        return revenueForOwner(ownerId);
    }

    // Recent orders ascending for owner
    public List<ProductOrder> recentOrdersForOwner(Long ownerId) {
        if (ownerId == null) return Collections.emptyList();
        return productOrderRepository.findByProductOwnerIdOrderByOrderDateDesc(ownerId);
    }

    // Recent orders ascending for all
    public List<ProductOrder> recentOrdersAll() {
        return productOrderRepository.findAllByOrderByOrderDateAsc();
    }

    // Top products for all
    public List<TopProductSalesDTO> topProducts(int limit) {
        List<TopProductSalesDTO> all = productOrderRepository.getTopSellingProducts();
        if (all == null) return Collections.emptyList();
        return all.size() <= limit ? all : all.subList(0, limit);
    }

    // Top products for owner
    public List<TopProductSalesDTO> topProductsByOwner(Long ownerId, int limit) {
        if (ownerId == null) return Collections.emptyList();
        List<TopProductSalesDTO> all = productOrderRepository.getTopSellingProductsByOwner(ownerId);
        if (all == null) return Collections.emptyList();
        return all.size() <= limit ? all : all.subList(0, limit);
    }

    public YearlyRevenueSummaryDTO getYearlyRevenueSummary(int year, String currency) {
        return getYearlyRevenueSummary(year, currency, null, true);
    }

    public YearlyRevenueSummaryDTO getYearlyRevenueSummary(int year, String currency, Long ownerId, boolean isSuper) {
        List<ProductOrder> orders = isSuper
                ? productOrderRepository.findAll()
                : (ownerId != null ? productOrderRepository.findByProductOwnerId(ownerId) : Collections.emptyList());

        Map<Integer, Double> monthlyTotals = new TreeMap<>();
        Map<Integer, Long> monthlyOrderCounts = new TreeMap<>();
        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};

        for (int i = 1; i <= 12; i++) {
            monthlyTotals.put(i, 0.0);
            monthlyOrderCounts.put(i, 0L);
        }

        double totalRevenue = 0.0;
        for (ProductOrder order : orders) {
            if (order == null || order.getOrderDate() == null || order.getPrice() == null || order.getQuantity() == null) {
                continue;
            }

            String status = order.getStatus();
            if (status == null || !status.equalsIgnoreCase("DELIVERED")) {
                continue;
            }

            Calendar calendar = Calendar.getInstance();
            calendar.setTime(order.getOrderDate());
            if (calendar.get(Calendar.YEAR) != year) {
                continue;
            }

            int month = calendar.get(Calendar.MONTH) + 1;
            double revenueForOrder = order.getPrice() * order.getQuantity();
            monthlyTotals.put(month, monthlyTotals.getOrDefault(month, 0.0) + revenueForOrder);
            monthlyOrderCounts.put(month, monthlyOrderCounts.getOrDefault(month, 0L) + 1L);
            totalRevenue += revenueForOrder;
        }

        String normalizedCurrency = (currency == null || currency.isBlank()) ? "INR" : currency.toUpperCase();
        List<MonthlyRevenueDTO> monthlyRevenue = new ArrayList<>();
        for (int i = 0; i < 12; i++) {
            int monthNumber = i + 1;
            double monthRevenue = monthlyTotals.getOrDefault(monthNumber, 0.0);
            monthlyRevenue.add(new MonthlyRevenueDTO(months[i], round(monthRevenue)));
        }

        return new YearlyRevenueSummaryDTO(year, normalizedCurrency, round(totalRevenue), monthlyRevenue);
    }

    public MonthlyOrderRevenueSummaryDTO getMonthlyOrderRevenueSummary(int year, Long ownerId, boolean isSuper) {
        List<ProductOrder> orders = isSuper
                ? productOrderRepository.findAll()
                : (ownerId != null ? productOrderRepository.findByProductOwnerId(ownerId) : Collections.emptyList());

        Map<Integer, Double> monthlyTotals = new TreeMap<>();
        Map<Integer, Long> monthlyOrderCounts = new TreeMap<>();
        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};

        for (int i = 1; i <= 12; i++) {
            monthlyTotals.put(i, 0.0);
            monthlyOrderCounts.put(i, 0L);
        }

        for (ProductOrder order : orders) {
            if (order == null || order.getOrderDate() == null || order.getPrice() == null || order.getQuantity() == null) {
                continue;
            }

            String status = order.getStatus();
            if (status == null || !status.equalsIgnoreCase("DELIVERED")) {
                continue;
            }

            Calendar calendar = Calendar.getInstance();
            calendar.setTime(order.getOrderDate());
            if (calendar.get(Calendar.YEAR) != year) {
                continue;
            }

            int month = calendar.get(Calendar.MONTH) + 1;
            double revenueForOrder = order.getPrice() * order.getQuantity();
            monthlyTotals.put(month, monthlyTotals.getOrDefault(month, 0.0) + revenueForOrder);
            monthlyOrderCounts.put(month, monthlyOrderCounts.getOrDefault(month, 0L) + 1L);
        }

        List<MonthlyOrderRevenueDTO> ordersData = new ArrayList<>();
        for (int i = 0; i < 12; i++) {
            int monthNumber = i + 1;
            ordersData.add(new MonthlyOrderRevenueDTO(
                    months[i],
                    round(monthlyTotals.getOrDefault(monthNumber, 0.0)),
                    monthlyOrderCounts.getOrDefault(monthNumber, 0L)
            ));
        }

        return new MonthlyOrderRevenueSummaryDTO(year, ordersData);
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    // Total review with monthly breakdown for all
    // Total review with monthly breakdown for owner
    // Total review with monthly breakdown for all
    // Total review with monthly breakdown for owner


}
