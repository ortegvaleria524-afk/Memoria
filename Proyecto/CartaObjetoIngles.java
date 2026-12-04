import javax.swing.ImageIcon;
import java.awt.Image; // redimencionaa las imagenes 

public class CartaObjetoIngles extends Carta {

    private ImageIcon imagen;

    public CartaObjetoIngles(String nombre, ImageIcon imagen) {
        super(nombre);
        this.imagen = imagen;
    }

    public ImageIcon getImagen() { 
   Image imagenEscalada = imagen.getImage().getScaledInstance(100,100, Image.SCALE_SMOOTH);
        return new ImageIcon(imagenEscalada);
    }

    @Override
    public String obtenerCategoria() {
        return "Objetos en Ingles";
    }
}
