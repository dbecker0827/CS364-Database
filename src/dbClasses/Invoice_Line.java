package dbClasses;

public class Invoice_Line {
    private int Invoice_Line_ID;
    private Invoice invoice;
    private Guitar guitar;
    private float Sale_Price;

    public Invoice_Line(Invoice invoice, Guitar guitar, float sale_Price) {
        this.invoice = invoice;
        this.guitar = guitar;
        Sale_Price = sale_Price;
    }

    public Invoice_Line(int invoice_Line_ID, Invoice invoice, Guitar guitar, float sale_Price) {
        Invoice_Line_ID = invoice_Line_ID;
        this.invoice = invoice;
        this.guitar = guitar;
        Sale_Price = sale_Price;
    }

    public Invoice getInvoice() {
        return invoice;
    }

    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }

    public Guitar getGuitar() {
        return guitar;
    }

    public void setGuitar(Guitar guitar) {
        this.guitar = guitar;
    }

    public float getSale_Price() {
        return Sale_Price;
    }

    public void setSale_Price(float sale_Price) {
        Sale_Price = sale_Price;
    }
}
