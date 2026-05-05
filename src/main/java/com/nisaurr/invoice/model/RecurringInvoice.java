//inheritance
package com.nisaurr.invoice.model;

import java.util.Date;

public class RecurringInvoice extends Invoice{
    private int intervalDays;

    public RecurringInvoice (String id, String clientName, double amount, int intervalDays){
        super(id, clientName, amount);
        this.intervalDays = intervalDays;
    }

    public int getIntervalDays(){
        return intervalDays;
    }
    public String toString(){
        return super.toString() + ", repeatsEvery = " + intervalDays + "days";
    }
}
