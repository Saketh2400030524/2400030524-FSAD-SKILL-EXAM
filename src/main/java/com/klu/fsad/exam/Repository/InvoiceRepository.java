package com.klu.fsad.exam.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.fsad.exam.Model.InvoiceModel;

public interface InvoiceRepository extends JpaRepository<InvoiceModel, Integer> {

}