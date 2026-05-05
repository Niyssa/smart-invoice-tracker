package com.nisaurr.invoice.model;

public interface Printable {
    void printSummary();
    String generatePdf();
}
