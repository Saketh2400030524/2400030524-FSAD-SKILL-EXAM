package com.klu.fsad.exam.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.fsad.exam.Model.InvoiceModel;
import com.klu.fsad.exam.Service.InvoiceService;

@RestController
@RequestMapping("/invoice")
public class InvoiceController {

    @Autowired
    InvoiceService service;

    @PostMapping("/add")
    public InvoiceModel addInvoice(@RequestBody InvoiceModel inv) {
        return service.addInvoice(inv);
    }

    @GetMapping("/all")
    public List<InvoiceModel> getInvoices() {
        return service.getInvoices();
    }
}