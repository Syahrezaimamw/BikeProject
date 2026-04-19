package bikeproject;
public interface BikeParts {

    // constant
    public final String MAKE = "Oracle Bikes";

    // methods that must be implemented
    public String getHandleBars();
    public void setHandleBars(String newValue);

    public String getTyres();
    public void setTyres(String newValue);

    public String getSeatType();
    public void setSeatType(String newValue);

}