import javax.swing.ImageIcon;

public class JuegoMemorama {

    private Carta carta1;
    private Carta carta2;
    private int errores;
    private Mazo mazo;

    public JuegoMemorama() {

        errores = 0;
        mazo = new Mazo();
        crearCartas(); 
        mazo.mezclar(); // constructor

 }

    private void crearCartas() { // metodo para crearcaratas 
// creacion de las parejas total 10 parejas 
    ImageIcon book = new ImageIcon("imagenes/book.png");
    mazo.agregarCarta( new CartaObjetoIngles("book",book));
    mazo.agregarCarta( new CartaObjetoIngles("book", book));
   
    ImageIcon tree = new ImageIcon("imagenes/tree.png");
    mazo.agregarCarta( new CartaObjetoIngles("tree",tree));
    mazo.agregarCarta( new CartaObjetoIngles("tree", tree));
    
    ImageIcon door = new ImageIcon("imagenes/door.png");
    mazo.agregarCarta( new CartaObjetoIngles("door",door));
    mazo.agregarCarta( new CartaObjetoIngles("door", door));

    ImageIcon dog = new ImageIcon("imagenes/dog.png");
    mazo.agregarCarta( new CartaObjetoIngles("dog",dog));
    mazo.agregarCarta( new CartaObjetoIngles("dog",dog));
  
    ImageIcon desk = new ImageIcon("imagenes/desk.png");
    mazo.agregarCarta( new CartaObjetoIngles("desk",desk));
    mazo.agregarCarta( new CartaObjetoIngles("desk", desk));
    
    ImageIcon bed = new ImageIcon("imagenes/bed.png");
    mazo.agregarCarta( new CartaObjetoIngles("bed",bed));
    mazo.agregarCarta( new CartaObjetoIngles("bed", bed));
      
    ImageIcon chair = new ImageIcon("imagenes/chair.png");
    mazo.agregarCarta( new CartaObjetoIngles("chair",chair));
    mazo.agregarCarta( new CartaObjetoIngles("chair",chair));
      
    ImageIcon bag = new ImageIcon("imagenes/bag.png");
    mazo.agregarCarta( new CartaObjetoIngles("bag",bag));
    mazo.agregarCarta( new CartaObjetoIngles("bag", bag));

    ImageIcon car = new ImageIcon("imagenes/car.png");
    mazo.agregarCarta( new CartaObjetoIngles("car",car));
    mazo.agregarCarta( new CartaObjetoIngles("car",car));

    ImageIcon airplane = new ImageIcon("imagenes/airplane.png");
    mazo.agregarCarta( new CartaObjetoIngles("airplane",airplane));
    mazo.agregarCarta( new CartaObjetoIngles("airplane",airplane));

}

    // Obtener una carta del mazo
    public Carta obtenerCarta(int posicion) {
        return mazo.obtenerCarta(posicion);
    }

    public int getCantidadCartas() {
        return mazo.getCantidadCartas();
    }

    // Registrar la primera y segunda carta seleccionada
    public void seleccionarCarta(Carta carta) {

        if (carta1 == null) {
            carta1 = carta;
        } else if (carta2 == null) {
            carta2 = carta;
        }
}
    public boolean verificarCartas() {

        if(carta1 == null || carta2 == null) {
            return false;
        }

        return carta1.getNombre().equals( carta2.getNombre());
    }


      // Limpiar la selección
    public void limpiarSeleccion() {
        carta1 = null;
        carta2 = null;
    }

    public void incrementarErrores() {
        errores++;
    }

    public int getErrores() {
        return errores;
    }

    public void reiniciarJuego() {
        errores = 0;
        carta1 = null;
        carta2 = null;
        mazo.mezclar();
    }

  //*  public Mazo getMazo() {
  //       return mazo;}
}
