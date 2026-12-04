import javax.swing.SwingUtilities;
//import javax.swing.ImageIcon;
public class MemoramaIngles {

    public static void main(String[] args) {
 
        SwingUtilities.invokeLater(() -> {
        JuegoMemorama juego = new JuegoMemorama();
        VentanaJuego ventana =new VentanaJuego(juego);
        ventana.setVisible(true);
       });
   }
}
