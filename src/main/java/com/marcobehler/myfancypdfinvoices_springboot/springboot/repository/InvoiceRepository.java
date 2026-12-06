package com.marcobehler.myfancypdfinvoices_springboot.springboot.repository;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.marcobehler.myfancypdfinvoices_springboot.model.Invoice;
public interface InvoiceRepository extends CrudRepository <Invoice, String>{
    
    @Query ("SELECT id , pdf_url, user_id, amount FROM \"invoices\" WHERE user_id = :userId")
    Iterable<Invoice> findByUserId(@Param("userId") String userId);
}
