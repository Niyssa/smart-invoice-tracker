package com.nisaurr.invoice;

import com.nisaurr.invoice.model.Invoice;
import com.nisaurr.invoice.model.RecurringInvoice;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
public class App {
    private static final Logger log = LogManager.getLogger(App.class);

    public static void main(String[] args){
        log.info("Smart Invoice Tracker starting...");

        //1. Encapsulation
        Invoice inv1 = new Invoice("INV-001", "Ahmad Sdn Bhd", 500.0);
        inv1.markAsSent();
        inv1.markAsPaid();
        log.info("Created invoice: {}, Status: {}", inv1.getId(), inv1.getStatus());

        //2. Inheritance
        RecurringInvoice rec1 = new RecurringInvoice("INV-002", "Razif Corp", 200.0, 30);
        rec1.markAsSent();
        log.info("Recurring invoice: {}, repeats every {} days",
                rec1.getClientName(), rec1.getIntervalDays());

        //3. polymorphism
        List<Invoice> allInvoices = new ArrayList<>();
        allInvoices.add(inv1);
        allInvoices.add(rec1);
        allInvoices.add(new Invoice("INV-003", "Siti Enterprise", 1200.0));

        double total = 0;
        for(Invoice inv : allInvoices ) {
            total += inv.getAmount();
            inv.printSummary(); //print itself invoice - INTERFACE
            System.out.println("PDF: " + inv.generatePdf());
            System.out.println("----");
        }
            log.info("Total invoice value: RM {}", total);
            log.info("App finished successfully.");
    }
}
