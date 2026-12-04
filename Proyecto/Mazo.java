import java.util.ArrayList;
import java.util.Collections;

public class Mazo {

    private ArrayList<Carta> cartas;

    public Mazo(){ cartas = new ArrayList<>();
    }


    public void agregarCarta(Carta carta) {
        cartas.add(carta);
    }

    public void mezclar() {
        Collections.shuffle(cartas);
    }

  public Carta obtenerCarta(int posicion) {
        return cartas.get(posicion);
    }

    public int getCantidadCartas() {
        return cartas.size();
    }
}


 //   public ArrayList<Carta> obtenerCartas() {
        //return cartas;
