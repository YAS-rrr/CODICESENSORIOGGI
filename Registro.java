import java.util.Arrays;
public class Registro {

    private Sensori[] sensori;
    private int confronto;
    private int contatore;

    public Registro(int grandezzaArrays){
        sensori = new Sensori[grandezzaArrays];
        confronto = grandezzaArrays;
        contatore = 0;
    }

    public void addSensori(Sensori nuovosensori){
        if(contatore < confronto){
            sensori[contatore]= nuovosensori;
            contatore++;
        }
        else if(contatore >= confronto){
            Sensori[] sensori2 = Arrays.copyOf(sensori, sensori.length*2);
            sensori = sensori2;
            confronto = sensori2.length;
            contatore++;
        }
    }

    public void eliminaSensoreIP (String IPdaeliminare){
        for(int i=0; i<confronto; i++){
            if(sensori[i].getiPV4().equals(IPdaeliminare));{
             sensori[i]=null;
            }
        }
    }

    public Coordinate trovaSensoreIP (String IPdatrovare) {
        for (int i = 0; i < sensori.length; i++) {
            if (sensori[i].getiPV4().equals(IPdatrovare)) ;
            {
                return sensori[i].getCoordinate();
            }
        }
        return null;
    }

}
