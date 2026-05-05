//encapsulation
package com.nisaurr.invoice.model;
public class Invoice implements Printable {
    private String id;
    private String clientName;
    private double amount;
    private String status;

    public Invoice(String id, String clientName, double amount){
        this.id = id;
        this.clientName = clientName;
        this.amount = amount;
        this.status = "DRAFT";
    }

    public String getId() {
        return id;
    }

    public String getClientName() {
        return clientName;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    public void markAsSent(){
        if(this.status.equals("DRAFT")){
            this.status = "SENT";
        }
    }
    public void markAsPaid(){
        if(this.status.equals("SENT")){
            this.status = "PAID";
        }
    }
    @Override
    public String toString() {
        return "Invoice{id= " + id + ", client= " + clientName +
                ", amount= " + amount + ", status =" + status + "}";
    }
    @Override
    public void printSummary(){
        System.out.println("ID      : " + id);
        System.out.println("Client  : " + clientName);
        System.out.println("Amount  : RM " + amount);
        System.out.println("Status  : " + status);
    }
    @Override
    public String generatePdf(){
        return "invoice_" + id + ".pdf";
    }
}

