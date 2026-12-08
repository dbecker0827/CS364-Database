public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        Database db = new Database();
        db.connect();
        System.out.println("Attempting to get a customer\n");

        try{
            Customer c = db.getCustomerByID(1);
            System.out.println(c.ToString());
        } catch(Exception e){
            System.out.println(e.getMessage());
        }




        db.disconnect();
    }
}