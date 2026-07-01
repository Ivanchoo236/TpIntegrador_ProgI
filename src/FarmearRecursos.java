
public class FarmearRecursos implements Actividad {

    private Personaje personaje;

    public FarmearRecursos(Personaje personaje) {
        this.personaje = personaje;
    }

    @Override
    public void iniciarMision() {
        System.out.println(personaje.getNombre() + " sale a recolectar recursos por el bosque encantado...");
    }

    @Override
    public double calcularRecompensaOropela() {
        // Recompensa base simple, igual para todas las clases
        return personaje.getNivel() * 10.0;
    }

    // ---- SOBRECARGA: version con bonus extra (usada en EventoGlobal) ----
    public double calcularRecompensaOropela(double bonusPorcentaje) {
        return calcularRecompensaOropela() * (1 + bonusPorcentaje);
    }
}
