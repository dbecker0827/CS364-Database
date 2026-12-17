package dbClasses;

public class Customer {
    private int Customer_ID;
    private String Customer_FName;
    private String Customer_LName;
    private String Customer_StreetAddress;



    public Customer(String fName, String lName, String address){
        this.Customer_FName = fName;
        this.Customer_LName = lName;
        this.Customer_StreetAddress = address;
    }

    public Customer(int ID, String fName, String lName, String address){
        this.Customer_ID = ID;
        this.Customer_FName = fName;
        this.Customer_LName = lName;
        this.Customer_StreetAddress = address;
    }

    public void setCustomer_ID(int value){
        this.Customer_ID = value;
    }

    public int getCustomer_ID(){
        return this.Customer_ID;
    }

    public String getCustomer_FName() {
        return Customer_FName;
    }

    public String getCustomer_LName() {
        return Customer_LName;
    }

    public String getCustomer_StreetAddress() {
        return Customer_StreetAddress;
    }

    public String ToString(){
        return String.format("ID: %s\nFName: %s\nLName: %s\nAddress: %s\n", this.Customer_ID, this.Customer_FName, this.Customer_LName, this.Customer_StreetAddress);
    }
}
