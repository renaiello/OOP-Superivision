package Supervision3;

public class AssetLocation2 {
    private String description;
    private int ID;
    private double latitude;
    private double longitude;
    private boolean mutable;

    public AssetLocation2(String desc, int ID, double latitude, double longitude, boolean mutable){
        this.description = desc;
        this.ID = ID;
        this.latitude = latitude;
        this.longitude = longitude;
        this.mutable = mutable;
    }

    public String getDescription(){return this.description;}
    public int getID(){return this.ID;}
    public double getLatitude(){return this.latitude;}
    public double getLongitude(){return this.longitude;}

    public void setDescription(String newDesc){if (this.mutable) {this.description = newDesc;}}
    public void setID(int newID){if (this.mutable) {this.ID = newID;}}
    public void setLatitude(double newLatitude){if (this.mutable) {this.latitude = newLatitude;}}
    public void setLongitude(double newLongitude){if (this.mutable) {this.longitude = newLongitude;}}
}
