/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

package com.sena.alejo.service;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.itextpdf.text.DocumentException;
import com.sena.alejo.dto.CustomerPurchaseHistoryDTO;
import com.sena.alejo.dto.ReportDTO;

/**
 *
 */
public interface ReportService {

    Page<ReportDTO> findAll(Pageable pageable);
    Page<ReportDTO> getAllWithFilters(String productName, String paymentMethod, Pageable pageable );
    Page<CustomerPurchaseHistoryDTO>getCustomerPurchaseHistory(Long customerId, Pageable pageable);
    ReportDTO getReportById(Long reportId);
    byte[] generatePurchaseReport(Long reportId) throws DocumentException;
    byte[] generatePurchaseHistoryPdf(Long customerId) throws DocumentException;
    long getTotalSales();
    long getTotalTransactions();
    long getSellingProduct();
    long getSellingCategory();
   


}

