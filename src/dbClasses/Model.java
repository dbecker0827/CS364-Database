package dbClasses;

public class Model {
    private int ModelID;
    private String Model_Name;
    private String Model_Brand;
    private int Model_Strings;
    private String Model_BodyType;

    public Model(String model_Name, String model_Brand, int model_Strings, String model_BodyType) {
        Model_Name = model_Name;
        Model_Brand = model_Brand;
        Model_Strings = model_Strings;
        Model_BodyType = model_BodyType;
    }

    public Model(int modelID, String model_Name, String model_Brand, int model_Strings, String model_BodyType) {
        ModelID = modelID;
        Model_Name = model_Name;
        Model_Brand = model_Brand;
        Model_Strings = model_Strings;
        Model_BodyType = model_BodyType;
    }

    public int getModelID(){
        return this.ModelID;
    }

    public String getModel_Name() {
        return Model_Name;
    }

    public void setModel_Name(String model_Name) {
        Model_Name = model_Name;
    }

    public String getModel_Brand() {
        return Model_Brand;
    }

    public void setModel_Brand(String model_Brand) {
        Model_Brand = model_Brand;
    }

    public int getModel_Strings() {
        return Model_Strings;
    }

    public void setModel_Strings(int model_Strings) {
        Model_Strings = model_Strings;
    }

    public String getModel_BodyType() {
        return Model_BodyType;
    }

    public void setModel_BodyType(String model_BodyType) {
        Model_BodyType = model_BodyType;
    }
}
