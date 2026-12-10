package Supervision3;

public class AssetLocation {
    private String description;
    private int ID;
    private double latitude;
    private double longitude;

    public AssetLocation(String desc, int ID, double latitude, double longitude){
        this.description = desc;
        this.ID = ID;
        this.latitude = latitude;
        this.longitude = longitude;
    }


    // James: The key thing missing is validation of the latitude and longitude inputs to be in the correct range
    public String getDescription(){return this.description;}
    public int getID(){return this.ID;}
    public double getLatitude(){return this.latitude;}
    public double getLongitude(){return this.longitude;}

    public void setDescription(String newDesc){this.description = newDesc;}
    public void setID(int newID){this.ID = newID;}
    public void setLatitude(double newLatitude){this.latitude = newLatitude;}
    public void setLongitude(double newLongitude){this.longitude = newLongitude;}
}
