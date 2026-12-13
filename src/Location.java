public class Location {
    private int Location_ID;
    private String Location_StreetAddress;
    private Employee Manager;

    public Location(String location_StreetAddress) {
        Location_StreetAddress = location_StreetAddress;
    }

    public void setManager(Employee emp){
        this.Manager = emp;
    }
}
