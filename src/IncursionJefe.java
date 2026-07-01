
public class IncursionJefe implements Actividad {

    private Personaje personaje;

    public IncursionJefe(Personaje personaje) {
        this.personaje = personaje;
    }

    @Override
    public void iniciarMision() {
        System.out.println(personaje.getNombre() + " se enfrenta al Jefe de la Incursion cara a cara...");
    }

    @Override
    public double calcularRecompensaOropela() {
        double base = personaje.getNivel() * 25.0;
        // Los guerreros ganan mas en incursiones (mas resistencia en combate directo)
        if (personaje instanceof Guerrero) {
            base *= 1.5;
        }
        return base;
    }

    // ---- SOBRECARGA: version con bonus extra (usada en EventoGlobal) ----
    public double calcularRecompensaOropela(double bonusPorcentaje) {
        return calcularRecompensaOropela() * (1 + bonusPorcentaje);
    }
}
