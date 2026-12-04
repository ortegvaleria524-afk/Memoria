
import javax.swing.*;
import java.awt.*;

public class VentanaJuego extends JFrame {

    private JuegoMemorama juego;
    private JPanel boardPanel;
    private JLabel textLabel;
    private JButton restartButton;
    private JButton[] cartas;

    private ImageIcon reverso;

    private int primeraCarta = -1;
    private int segundaCarta = -1;

    private boolean[] parejasEncontradas;
    private boolean bloqueado = false;
    private boolean mostrandoCartas = true;

    private Timer temporizador;
    private Timer tiempoInicial;

    public VentanaJuego(JuegoMemorama juego) {
        this.juego = juego;
        inicializarComponentes();
    }

    public void inicializarComponentes() {

        setTitle("Memorama de Objetos en Ingles");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        textLabel = new JLabel("Errores: 0");
        textLabel.setHorizontalAlignment(JLabel.CENTER);
        add(textLabel, BorderLayout.NORTH);

        boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(4, 5, 5, 5));

        reverso = new ImageIcon("imagenes/reverso.png");

        int cantidad = juego.getCantidadCartas();

        cartas = new JButton[cantidad];
        parejasEncontradas = new boolean[cantidad];

        // Crear los botones de las cartas
        for (int i = 0; i < cantidad; i++) {

            final int posicion = i;

            cartas[i] = new JButton(reverso);
            cartas[i].setText("");
            cartas[i].setMargin(new Insets(2, 2, 2, 2));

            cartas[i].addActionListener(e -> seleccionarCarta(posicion));

            boardPanel.add(cartas[i]);
        }

        add(boardPanel, BorderLayout.CENTER);

        restartButton = new JButton("Reiniciar Juego");
        restartButton.addActionListener(e -> reiniciarTablero());

        add(restartButton, BorderLayout.SOUTH);

        // Mostrar las imágenes durante 2 segundos
        iniciarTiempoDeObservacion();
    }

    // Mostrar las imágenes y después voltearlas
    private void iniciarTiempoDeObservacion() {

        mostrandoCartas = true;
        bloqueado = true;

        for (int i = 0; i < cartas.length; i++) {
            cartas[i].setIcon(juego.obtenerCarta(i).getImagen());
        }

        tiempoInicial = new Timer(1000, e -> {

            for (int i = 0; i < cartas.length; i++) {
                cartas[i].setIcon(reverso);
            }

            mostrandoCartas = false;
            bloqueado = false;
        });

        tiempoInicial.setRepeats(false);
        tiempoInicial.start();
    }

    // Seleccionar las cartas
    private void seleccionarCarta(int posicion) {

        if (mostrandoCartas || bloqueado || parejasEncontradas[posicion]) {
            return;
        }

        if (posicion == primeraCarta) {
            return;
        }

        cartas[posicion].setIcon(
            juego.obtenerCarta(posicion).getImagen()
        );

        if (primeraCarta == -1) {
            primeraCarta = posicion;
            juego.seleccionarCarta(juego.obtenerCarta(posicion)
            );

        } else {

            segundaCarta = posicion;

            juego.seleccionarCarta(juego.obtenerCarta(posicion)
            );

            comprobarPareja();
        }
    }

    // Comprobar si las cartas son iguales
    private void comprobarPareja() {

        if (juego.verificarCartas()) {

            parejasEncontradas[primeraCarta] = true;
            parejasEncontradas[segundaCarta] = true;

            limpiarSeleccion();
            comprobarVictoria();

        } else {

            juego.incrementarErrores();
            mostrarErrores();

            bloqueado = true;

            temporizador = new Timer(1000, e -> {

                cartas[primeraCarta].setIcon(reverso);
                cartas[segundaCarta].setIcon(reverso);

                limpiarSeleccion();

                bloqueado = false;
            });

            temporizador.setRepeats(false);
            temporizador.start();
        }
    }

    // Limpiar las cartas seleccionadas
    private void limpiarSeleccion() {

        primeraCarta = -1;
        segundaCarta = -1;
        juego.limpiarSeleccion();
    }
    // Mostrar el número de errores
    public void mostrarErrores() {
      textLabel.setText("Errores: " + juego.getErrores());
    }

    // Comprobar si todas las parejas fueron encontradas
    private void comprobarVictoria() {

        for (boolean encontrada : parejasEncontradas) {
            if (!encontrada) {
                return;
            }
        }

        JOptionPane.showMessageDialog(
            this,
            "¡Felicidades! Has encontrado todas las parejas."
        );
    }
    // Reiniciar el juego
    private void reiniciarTablero() {

        if (temporizador != null && temporizador.isRunning()) {
            temporizador.stop();
        }

        if (tiempoInicial != null && tiempoInicial.isRunning()) {
            tiempoInicial.stop();
        }

        juego.reiniciarJuego();

        limpiarSeleccion();

        bloqueado = true;
        mostrandoCartas = true;

        for (int i = 0; i < cartas.length; i++) {

            parejasEncontradas[i] = false;
            cartas[i].setIcon(reverso);
        }

        mostrarErrores();

        // Volver a mostrar las imágenes durante 2 segundos
        iniciarTiempoDeObservacion();
    }
}








/*lemento	Función
mostrandoCartas	Indica si estamos en el tiempo de observación.
tiempoInicial	Controla los 2 segundos iniciales.
iniciarTiempoDeObservacion()	Muestra las imágenes y después las voltea.
reiniciarTablero()	Reinicia el juego y vuelve a mostrar las imágenes.

Un detalle importante: utilizamos Timer de Swing, que permite esperar sin congelar la interfaz. Además, conservamos el temporizador de un segundo para que las cartas incorrectas permanezcan visibles antes de voltearse.*/
