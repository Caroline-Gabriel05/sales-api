package com.example.sales.dto;

public class SellerReportDTO {

    // Campos do relatório
    private Long sellerId; // ID vendedor
    private String sellerName; // Nome vendedor
    private Double totalSales; // Total das vendas do vendedor
    private Double avgDailySales; // Média diária

    public SellerReportDTO(Long sellerId, String sellerName, Double totalSales, Double avgDailySales) {
        this.sellerId = sellerId;
        this.sellerName = sellerName;
        this.totalSales = totalSales;
        this.avgDailySales = avgDailySales;
    }

    public Long getSellerId() {
        return sellerId;
    }

    public String getSellerName() {
        return sellerName;
    }

    public Double getTotalSales() {
        return totalSales;
    }

    public Double getAvgDailySales() {
        return avgDailySales;
    }
}