import javax.swing.JOptionPane;
import java.util.Random;

//  Clase base
class Vehiculo {
    protected String marca;
    protected int velocidadMaxima;
    protected int velocidadActual;
     public Vehiculo(String marca, int velocidadMaxima) {
        this.marca = marca;
        this.velocidadMaxima = velocidadMaxima;
        this.velocidadActual = 0;
    }

    public void conducir() {
        JOptionPane.showMessageDialog(null,
                "El vehículo de marca " + marca + " está avanzando a " + velocidadActual + " km/h");
    }
      public void cambiarVelocidad(int cambio) {
        velocidadActual += cambio;

         if (velocidadActual > velocidadMaxima) {
            velocidadActual = velocidadMaxima;
        }

        if (velocidadActual < 0) {
            velocidadActual = 0;
        }
        JOptionPane.showMessageDialog(null,
                "Nueva velocidad de " + marca + ": " + velocidadActual + " km/h");
    }

      public void velocidadAleatoria(int minimo, int maximo) {
        Random random = new Random();
     velocidadActual = random.nextInt(maximo - minimo + 1) + minimo;
    }
}
//  Clase Moto
class Moto extends Vehiculo {
       private boolean tieneSidecar;

    public Moto(String marca, int velocidadMaxima, boolean tieneSidecar) {
        super(marca, velocidadMaxima);
        this.tieneSidecar = tieneSidecar;
    }

    @Override
    public void conducir() {
        JOptionPane.showMessageDialog(null,
                "La moto de marca " + marca + " avanza a " + velocidadActual + " km/h");
    }
}

   //  Clase Bus
class Bus extends Vehiculo {
    private int capacidadPasajeros;

    public Bus(String marca, int velocidadMaxima, int capacidadPasajeros) {
        super(marca, velocidadMaxima);
        this.capacidadPasajeros = capacidadPasajeros;
    }
    @Override
    public void conducir() {
        JOptionPane.showMessageDialog(null,
                "El bus de marca " + marca + " lleva a " + capacidadPasajeros +
                        " personas a " + velocidadActual + " km/h");
    }
}
// Clase principal
public class Main {
    public static void main(String[] args) {

        Moto moto = new Moto("Yamaha", 180, false);
        Bus bus = new Bus("Mercedes", 120, 40);

        // Velocidad aleatoria inicial
        moto.velocidadAleatoria(40, 120);
        bus.velocidadAleatoria(20, 80);
 // Mostrar estado inicial
        moto.conducir();
        bus.conducir();

  // MENÚ PARA MOTO
        int opcionMoto = JOptionPane.showConfirmDialog(null,
                "¿Quieres subir la velocidad de la moto?\n(Si = Subir / No = Bajar)");

        int cambioMoto = Integer.parseInt(JOptionPane.showInputDialog("¿Cuántos km/h deseas cambiar?"));

        if (opcionMoto == JOptionPane.YES_OPTION) {
            moto.cambiarVelocidad(cambioMoto);
        } else {
            moto.cambiarVelocidad(-cambioMoto);
        }
        moto.conducir();

      //  MENÚ PARA BUS
        int opcionBus = JOptionPane.showConfirmDialog(null,
                "¿Quieres subir la velocidad del bus?\n(Si = Subir / No = Bajar)");

        int cambioBus = Integer.parseInt(JOptionPane.showInputDialog("¿Cuántos km/h deseas cambiar?"));

        if (opcionBus == JOptionPane.YES_OPTION) {
            bus.cambiarVelocidad(cambioBus);
        } else {
            bus.cambiarVelocidad(-cambioBus);
        }
        bus.conducir();
    }
}
