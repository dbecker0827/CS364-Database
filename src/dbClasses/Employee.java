package dbClasses;

public class Employee {
    private int Employee_ID;
    private String Employee_FName;
    private String Employee_LName;
    private float Employee_Salary;
    private int Location_ID;

    public Employee(String Employee_FName, String Employee_LName, float Employee_Salary, int Location_ID){
        this.Employee_FName = Employee_FName;
        this.Employee_LName = Employee_LName;
        this.Employee_Salary = Employee_Salary;
        this.Location_ID = Location_ID;
    }

    public Employee(int Employee_ID, String Employee_FName, String Employee_LName, float Employee_Salary, int Location_ID){
        this.Employee_ID = Employee_ID;
        this.Employee_FName = Employee_FName;
        this.Employee_LName = Employee_LName;
        this.Employee_Salary = Employee_Salary;
        this.Location_ID = Location_ID;
    }

    public int getEmployee_ID() {
        return Employee_ID;
    }

    public void setEmployee_ID(int employee_ID) {
        Employee_ID = employee_ID;
    }

    public String getEmployee_FName() {
        return Employee_FName;
    }

    public void setEmployee_FName(String employee_FName) {
        Employee_FName = employee_FName;
    }

    public String getEmployee_LName() {
        return Employee_LName;
    }

    public void setEmployee_LName(String employee_LName) {
        Employee_LName = employee_LName;
    }

    public float getEmployee_Salary() {
        return Employee_Salary;
    }

    public void setEmployee_Salary(float employee_Salary) {
        Employee_Salary = employee_Salary;
    }

    public int getLocation_ID() {
        return Location_ID;
    }

    public void setLocation_ID(int location_ID) {
        Location_ID = location_ID;
    }
}


