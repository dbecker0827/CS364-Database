package dbClasses;

public class Guitar {
    private int Guitar_ID;
    private float Guitar_Price;
    private String Guitar_Condition;
    private String Guitar_Status;
    private int ModelID;
    private int Location_ID;

    public Guitar(float guitar_Price, String guitar_Condition, String guitar_Status, int modelID, int location_ID) {
        Guitar_Price = guitar_Price;
        Guitar_Condition = guitar_Condition;
        Guitar_Status = guitar_Status;
        ModelID = modelID;
        Location_ID = location_ID;
    }

    public Guitar(int guitar_ID, float guitar_Price, String guitar_Condition, String guitar_Status, int modelID, int location_ID) {
        Guitar_ID = guitar_ID;
        Guitar_Price = guitar_Price;
        Guitar_Condition = guitar_Condition;
        Guitar_Status = guitar_Status;
        ModelID = modelID;
        Location_ID = location_ID;
    }

    public float getGuitar_Price() {
        return Guitar_Price;
    }

    public void setGuitar_Price(float guitar_Price) {
        Guitar_Price = guitar_Price;
    }

    public String getGuitar_Condition() {
        return Guitar_Condition;
    }

    public void setGuitar_Condition(String guitar_Condition) {
        Guitar_Condition = guitar_Condition;
    }

    public String getGuitar_Status() {
        return Guitar_Status;
    }

    public void setGuitar_Status(String guitar_Status) {
        Guitar_Status = guitar_Status;
    }

    public int getModelID() {
        return ModelID;
    }

    public void setModelID(int modelID) {
        ModelID = modelID;
    }

    public int getLocation_ID() {
        return Location_ID;
    }

    public void setLocation_ID(int location_ID) {
        Location_ID = location_ID;
    }
}
