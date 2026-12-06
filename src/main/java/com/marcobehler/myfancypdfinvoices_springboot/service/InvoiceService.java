package com.marcobehler.myfancypdfinvoices_springboot.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.marcobehler.myfancypdfinvoices_springboot.model.Invoice;
import com.marcobehler.myfancypdfinvoices_springboot.model.User;
import com.marcobehler.myfancypdfinvoices_springboot.springboot.repository.InvoiceRepository;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class InvoiceService {
    private final InvoiceRepository invoiceRepository;
    private final String cdnUrl;

    public InvoiceService(InvoiceRepository invoiceRepository, @Value("${cdn.url}") String cdnUrl ) {
        this.cdnUrl = cdnUrl;
        this.invoiceRepository=invoiceRepository;
      
    }

    @PostConstruct
    public void init() {
        System.out.println("Fetching PDF Template from S3...");
        // TODO download from s3 and save locally
    }

    @PreDestroy
    public void shutdown() {
        System.out.println("Deleting downloaded templates...");
        // TODO actual deletion of PDFs
    }

    @Transactional
    public Iterable<Invoice> findAll() {
        return invoiceRepository.findAll();
       
    }

    @Transactional(readOnly = true)
    public Iterable<Invoice> findByUserId(String userId) {
        return invoiceRepository.findByUserId(userId);
    }

    @Transactional
    public Invoice create(String userId, Integer amount) {
        String generatedPdfUrl = cdnUrl + "/images/default/sample.pdf";
        Invoice invoice = new Invoice();
        invoice.setPdfUrl(generatedPdfUrl);
        invoice.setUserId(userId);
        invoice.setAmount(amount);

        return invoiceRepository.save(invoice);
    }
}