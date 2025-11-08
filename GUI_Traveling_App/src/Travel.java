
public class Travel {
    // Attributes = Encapsulation 
    private String startLocation;
    private String endLocation;
    private String travelBy;

    // Constructor 
    public Travel(String startLocation, String endLocation, String travelBy) {
        this.startLocation = startLocation;
        this.endLocation = endLocation;
        this.travelBy = travelBy;
    }
    //---------------- Getters and Setters--------------------------------//
    public String getStartLocation() {
        return startLocation;
    }

    public void setStartLocation(String startLocation) {
        this.startLocation = startLocation;
    }

    public String getEndLocation() {
        return endLocation;
    }

    public void setEndLocation(String endLocation) {
        this.endLocation = endLocation;
    }

    public String getTravelBy() {
        return travelBy;
    }

    public void setTravelBy(String travelBy) {
        this.travelBy = travelBy;
        
    }
    // === toString() ===
    // Defines how the object should appear when displayed in text
    @Override
    public String toString() {
        return startLocation + " to " + endLocation + " by " + travelBy;    
    }
}
