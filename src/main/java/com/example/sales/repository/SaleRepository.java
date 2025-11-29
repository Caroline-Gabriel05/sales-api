package com.example.sales.repository;

import com.example.sales.dto.SellerReportDTO;
import com.example.sales.model.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface SaleRepository extends JpaRepository<Sale, Long> {
    // Query do relatório  
    @Query("""
        SELECT new com.example.sales.dto.SellerReportDTO(
            s.sellerId,
            s.sellerName,
            SUM(s.saleValue),
            SUM(s.saleValue) / COUNT(DISTINCT s.saleDate)
        )
        FROM Sale s
        WHERE s.saleDate BETWEEN :start AND :end
        GROUP BY s.sellerId, s.sellerName
        ORDER BY SUM(s.saleValue) DESC
    """)
    List<SellerReportDTO> getReport(LocalDate start, LocalDate end);
}

