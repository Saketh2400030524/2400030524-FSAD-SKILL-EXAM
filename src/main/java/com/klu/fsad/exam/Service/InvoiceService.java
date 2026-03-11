package com.klu.fsad.exam.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.fsad.exam.Model.InvoiceModel;
import com.klu.fsad.exam.Repository.InvoiceRepository;

@Service
public class InvoiceService {

    @Autowired
    InvoiceRepository repo;
    public InvoiceModel addInvoice(InvoiceModel inv) {
        return repo.save(inv);
    }
    public List<InvoiceModel> getInvoices() {
        return repo.findAll();
    }
}