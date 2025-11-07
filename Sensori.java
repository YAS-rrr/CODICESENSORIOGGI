import java.util.Date;

public class Sensori {
    private Coordinate coordinate;

    public Coordinate getCoordinate() {
        return coordinate;
    }

    public void setCoordinate(Coordinate coordinate) {
        this.coordinate = coordinate;
    }

    private Date datasostituzionebatteria;
    private Date ultimasostituzionebatteria;
    private String iPV4;

    public void setDatasostituzionebatteria(Date datasostituzionebatteria) {
        this.datasostituzionebatteria = datasostituzionebatteria;
    }

    public Date getDatasostituzionebatteria() {
        return datasostituzionebatteria;
    }

    public void setiPV4(String iPV4) {
        this.iPV4 = iPV4;
    }

    public String getiPV4() {
        return iPV4;
    }

    public void setUltimasostituzionebatteria(Date ultimasostituzionebatteria) {
        this.ultimasostituzionebatteria = ultimasostituzionebatteria;
    }

    public Date getUltimasostituzionebatteria() {
        return ultimasostituzionebatteria;
    }
    public Sensori(Date ultimasostituzionebatteria, String iPV4, Date datasostituzionebatteria,Coordinate coordinate) {
        this.datasostituzionebatteria = ultimasostituzionebatteria;
        this.iPV4 = iPV4;
        this.datasostituzionebatteria = datasostituzionebatteria;
        this.coordinate = coordinate;
    }


}