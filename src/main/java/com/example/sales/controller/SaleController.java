package com.example.sales.controller;

import com.example.sales.dto.SellerReportDTO;
import com.example.sales.model.Sale;
import com.example.sales.service.SaleService;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/sales")
public class SaleController {

    private final SaleService service;

    public SaleController(SaleService service) {
        this.service = service;
    }

    // Recebe requisição POST
    @PostMapping
    public ResponseEntity<Sale> create(@RequestBody Sale sale) {
        return ResponseEntity.ok(service.createSale(sale));
    }

    // Recebe requisição GET
    @GetMapping("/report")
    public ResponseEntity<List<SellerReportDTO>> report(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate
    ) {
        return ResponseEntity.ok(service.getReport(startDate, endDate));
    }
}
