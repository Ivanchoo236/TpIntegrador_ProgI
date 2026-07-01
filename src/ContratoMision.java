// ==========================================================
// CLASE CONTRATOMISION (equivalente a Turno)
// ==========================================================
import java.time.LocalDate;

public class ContratoMision {

    private Personaje personaje;
    private Jugador jugador;
    private Actividad actividad;
    private LocalDate fechaMision;

    public ContratoMision(Personaje personaje, Jugador jugador, Actividad actividad, LocalDate fechaMision) {
        this.personaje = personaje;
        this.jugador = jugador;
        this.actividad = actividad;
        this.fechaMision = fechaMision;
    }

    public void aceptarContrato() {
        System.out.println("\n" + jugador.getNickname() + " acepta un contrato para " + personaje.getNombre()
                + " el dia " + fechaMision);
        actividad.iniciarMision();
    }

    public void mostrarDetalleMision() {
        double recompensa = actividad.calcularRecompensaOropela();
        System.out.printf("Recompensa obtenida: %.2f monedas de Oropela%n", recompensa);
    }

    public Actividad getActividad() { return actividad; }
}
