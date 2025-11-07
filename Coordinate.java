public class Coordinate {
    private int id;

    private float longitude;
    private float latitudine;
    public Coordinate(float longitude, float latitude) {
        this.longitude = longitude;
        this.latitudine = latitude;
    }

    public void setLatitude(float latitude) {
        this.latitudine = latitude;
    }

    public void setLongitude(float longitude) {
        this.longitude = longitude;
    }

    public float getLatitude() {
        return latitudine;
    }

    public float getLongitude() {
        return longitude;
    }

    public boolean equals(Coordinate Confronto) {
        return latitudine== Confronto.latitudine && longitude== Confronto.longitude;
    }

    public String toString() {
        return "Latitude: " + getLatitude() + ", Longitude: " + getLongitude();
    }
}
