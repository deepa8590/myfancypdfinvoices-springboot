package com.marcobehler.myfancypdfinvoices_springboot.springboot.repository;

import org.springframework.data.repository.CrudRepository;

import com.marcobehler.myfancypdfinvoices_springboot.model.Invoice;
public interface InvoiceRepository extends CrudRepository <Invoice, String>{

    
}
