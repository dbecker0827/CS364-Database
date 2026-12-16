package dbClasses;

public class Location {
    private int Location_ID;
    private String Location_StreetAddress;
    private Employee Manager;

    private Employee[] Employees;
    private Guitar[] Inventory;

    public Location(int location_ID, String location_StreetAddress) {
        Location_ID = location_ID;
        Location_StreetAddress = location_StreetAddress;
    }

	public int getLocation_ID() {
        return Location_ID;
	}

    public Location(String location_StreetAddress) {
        Location_StreetAddress = location_StreetAddress;
    }

    public void setManager(Employee emp){
        this.Manager = emp;
    }
    public Employee getManager(){
        return this.Manager;
    }

    public String getLocation_StreetAddress() {
        return Location_StreetAddress;
    }

    public void setLocation_StreetAddress(String location_StreetAddress) {
        Location_StreetAddress = location_StreetAddress;
    }
}
