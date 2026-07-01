
public class EventoGlobal implements Actividad {

    private Personaje personaje;
    private FarmearRecursos farmeo;
    private Mazmorra mazmorra;
    private IncursionJefe incursion;

    public EventoGlobal(Personaje personaje) {
        this.personaje = personaje;
        this.farmeo = new FarmearRecursos(personaje);
        this.mazmorra = new Mazmorra(personaje);
        this.incursion = new IncursionJefe(personaje);
    }

    @Override
    public void iniciarMision() {
        System.out.println("*** EVENTO GLOBAL *** " + personaje.getNombre()
                + " participa en el gran evento que combina recoleccion, mazmorra e incursion!");
    }

    @Override
    public double calcularRecompensaOropela() {
        // Usa la version sobrecargada de cada actividad con un bonus de evento del 20%
        double total = farmeo.calcularRecompensaOropela(0.2)
                + mazmorra.calcularRecompensaOropela(0.2)
                + incursion.calcularRecompensaOropela(0.2);
        return total;
    }
}
