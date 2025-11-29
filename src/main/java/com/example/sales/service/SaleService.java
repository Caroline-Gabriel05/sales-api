package com.example.sales.service;

import com.example.sales.dto.SellerReportDTO;
import com.example.sales.model.Sale;
import com.example.sales.repository.SaleRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SaleService {

    private final SaleRepository repository;

    public SaleService(SaleRepository repository) {
        this.repository = repository;
    }

    // Criar venda
    public Sale createSale(Sale sale) {
        return repository.save(sale);
    }

    // Gerar relatório
    public List<SellerReportDTO> getReport(LocalDate start, LocalDate end) {
        return repository.getReport(start, end);
    }
}
