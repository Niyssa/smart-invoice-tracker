package com.nisaurr.invoice;

import com.nisaurr.invoice.model.Invoice;
import com.nisaurr.invoice.model.Printable;
import com.nisaurr.invoice.model.RecurringInvoice;
import com.nisaurr.invoice.service.InvoiceService;

public class Main {
    public static void main(String[] args) {

        // 1. encapsulation & inheritance
        Invoice oneTime = new Invoice("INV-001", "Ahmad Sdn Bhd", 500.00);
        RecurringInvoice monthly = new RecurringInvoice("INV-002", "Razif", 500.00, 30);

        monthly.markAsSent();
        System.out.println(monthly.getStatus());
        System.out.println(monthly.getIntervalDays());
        System.out.println(oneTime);
        System.out.println(monthly);

        // 2. polymorphysm
        //create the service - it manages the list
        InvoiceService service = new InvoiceService();

        // add Both types into the same service
        service.addInvoice(new Invoice("INV-001", "Ahmad sdn bhd", 500.00));
        service.addInvoice(new Invoice("INV-002", "Siti Enterprise", 1200.00));
        service.addInvoice(new RecurringInvoice("INV-003", "Razif Corp", 200.00, 30));
        service.addInvoice(new RecurringInvoice("INV-004", "TechMy Sdn Bhd", 800.00, 7));

        // service processes all of them
        service.printAllInvoices();

        // summary
        System.out.println("Total invoices: " + service.getTotalCount());
        System.out.println("Total Amount: RM "+ service.calculateTotal());

        // 3. interface
        Invoice inv = new Invoice("INV-001" , "Ahmad Sdn Bhd", 500.0);
        System.out.println(inv.generatePdf());

        Printable p = new Invoice("INV-002", "Siti Enterprise", 800.0);
        p.printSummary();
    }
}
