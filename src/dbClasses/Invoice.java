package dbClasses;

import java.time.LocalDate;

public class Invoice {
    private int Invoice_ID;
    private float Invoice_Total;
    private LocalDate date;
    private Customer cust;
    private Employee emp;

    public Invoice(float invoice_Total, LocalDate date, Customer cust, Employee emp) {
        Invoice_Total = invoice_Total;
        this.date = date;
        this.cust = cust;
        this.emp = emp;
    }

    public Invoice(int invoice_ID, float invoice_Total, LocalDate date, Customer cust, Employee emp) {
        Invoice_ID = invoice_ID;
        Invoice_Total = invoice_Total;
        this.date = date;
        this.cust = cust;
        this.emp = emp;
    }

    public int getInvoice_ID(){
        return this.Invoice_ID;
    }

    public float getInvoice_Total() {
        return Invoice_Total;
    }

    public void setInvoice_Total(float invoice_Total) {
        Invoice_Total = invoice_Total;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Customer getCust() {
        return cust;
    }

    public void setCust(Customer cust) {
        this.cust = cust;
    }

    public Employee getEmp() {
        return emp;
    }

    public void setEmp(Employee emp) {
        this.emp = emp;
    }
}
