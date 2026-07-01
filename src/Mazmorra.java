
public class Mazmorra implements Actividad {

    private Personaje personaje;

    public Mazmorra(Personaje personaje) {
        this.personaje = personaje;
    }

    @Override
    public void iniciarMision() {
        System.out.println(personaje.getNombre() + " desciende a una mazmorra corta llena de trampas...");
    }

    @Override
    public double calcularRecompensaOropela() {
        double base = personaje.getNivel() * 15.0;
        // Los magos ganan mas en mazmorras (dominan trampas magicas)
        if (personaje instanceof Mago) {
            base *= 1.5;
        }
        return base;
    }

    // ---- SOBRECARGA: version con bonus extra (usada en EventoGlobal) ----
    public double calcularRecompensaOropela(double bonusPorcentaje) {
        return calcularRecompensaOropela() * (1 + bonusPorcentaje);
    }
}
