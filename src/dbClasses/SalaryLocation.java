package dbClasses;

public class SalaryLocation {
    private int loc;
    private float sal;

    public SalaryLocation(int loc, float sal) {
        this.loc = loc;
        this.sal = sal;
    }

    public int getLoc() {
        return loc;
    }

    public void setLoc(int loc) {
        this.loc = loc;
    }

    public float getSal() {
        return sal;
    }

    public void setSal(float sal) {
        this.sal = sal;
    }
}
