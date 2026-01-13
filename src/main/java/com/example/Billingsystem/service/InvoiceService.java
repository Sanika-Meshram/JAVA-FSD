package com.example.Billingsystem.service;

import com.example.Billingsystem.dto.InvoiceRequestDTO;
import com.example.Billingsystem.model.Invoice;

import java.util.List;

public interface InvoiceService {
    Invoice createInvoice(InvoiceRequestDTO invoiceRequestDTO);
    Invoice getInvoiceById(long invoiceId);
    List<Invoice> getAllInvoice();
    Invoice getInvoiceByCustomerId(long customerId);
}
