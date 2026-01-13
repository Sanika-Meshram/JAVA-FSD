package com.example.Billingsystem.service;

import com.example.Billingsystem.dto.InvoiceRequestDTO;
import com.example.Billingsystem.model.*;
import com.example.Billingsystem.repository.CustomerRepository;
import com.example.Billingsystem.repository.InvoiceRepository;
import com.example.Billingsystem.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


@Service
//InvoiceRequestDTO - private Customer customer; private List<InvoiceItem> items; private int discount;
public class InvoiceServiceImpl implements InvoiceService{
    private final InvoiceRepository repository;

    public InvoiceServiceImpl(InvoiceRepository repository) {
        this.repository = repository;
    }

    @Override
    public Invoice createInvoice(InvoiceRequestDTO invoiceRequestDTO) {
        return repository.createInvoice(invoiceRequestDTO);
    }

    @Override
    public Invoice getInvoiceById(long invoiceId) {
        return repository.getInvoiceById(invoiceId);
    }

    @Override
    public List<Invoice> getAllInvoice() {
        return repository.getAllInvoice();
    }

    @Override
    public Invoice getInvoiceByCustomerId(long customerId) {
        return repository.getInvoiceByCustomerId(customerId);
    }


}