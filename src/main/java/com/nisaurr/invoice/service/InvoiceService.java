package com.nisaurr.invoice.service;

import com.nisaurr.invoice.model.Invoice;
import com.nisaurr.invoice.model.RecurringInvoice;

import java.util.ArrayList;
import java.util.List;

public class InvoiceService {
    //list all invoice
    private List<Invoice> invoices = new ArrayList<>();

    //add new invoice all type
    public void addInvoice(Invoice invoice){
        invoices.add(invoice);
        System.out.println("Added: " + invoice.getClientName());
    }

    //get all full list invoice
    public List<Invoice> getAllInvoices(){
        return invoices;
    }

    // calculate total
    public double calculateTotal(){
        double total = 0;
        for (Invoice inv : invoices) {
            total += inv.getAmount();
        }
            return total;
        }

    //print all - calls print summary on every invoice
    public void printAllInvoices(){
        System.out.println();
        System.out.println("===== All Invoice =====");
        for (Invoice inv : invoices) {
            inv.printSummary();
            System.out.println("PDF: " + inv.generatePdf());

            //check specific type
            if(inv instanceof RecurringInvoice){
                RecurringInvoice rec = (RecurringInvoice) inv;
                System.out.println("Repeats every: " + rec.getIntervalDays() + "days");
            }
            System.out.println("----------------------");
        }
    }
    //count how many invoices total
    public int getTotalCount(){
        return invoices.size();
    }
}
