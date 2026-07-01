// ==========================================================
// CLASE MAIN
// ==========================================================
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // ---- Creacion de 4 jugadores ----
        Jugador jugador1 = new Jugador("DarkSlayer", "Oro");
        Jugador jugador2 = new Jugador("LunaMaga", "Plata");
        Jugador jugador3 = new Jugador("IronFist", "Bronce");
        Jugador jugador4 = new Jugador("Nyx", "Platino");

        // ---- Creacion de personajes (Guerreros y Magos) ----
        Guerrero conan = new Guerrero("Conan", 12, "Epico", "Agresivo", 80);
        Mago merlin = new Mago("Merlin", 15, "Legendario", "Sabio", 95);
        Guerrero valeria = new Guerrero("Valeria", 9, "Raro", "Defensivo", 60);
        Mago elowen = new Mago("Elowen", 11, "Epico", "Misterioso", 70);

        // ---- Registro de personajes en cada jugador (uso de SOBRECARGA) ----
        jugador1.registrarPersonaje(conan);           // version simple
        jugador2.registrarPersonaje(merlin, 0);        // version con slot
        jugador3.registrarPersonaje(valeria);
        jugador4.registrarPersonaje(elowen);

        // Mostrar fichas -> demuestra SOBRESCRITURA (mostrarFicha distinta por clase)
        jugador1.mostrarMisPersonajes();
        jugador2.mostrarMisPersonajes();
        jugador3.mostrarMisPersonajes();
        jugador4.mostrarMisPersonajes();

        // ---- Demostrar inmutabilidad del idUnico (atributo final) ----
        System.out.println("\n--- Prueba de inmutabilidad de idUnico ---");
        System.out.println("ID de Conan antes: " + conan.getIdUnico());
        // conan.idUnico = "OTRO-ID";  // <-- Esta linea NO COMPILA porque idUnico es "final"
        System.out.println("ID de Conan despues: " + conan.getIdUnico() + " (no cambio, sigue siendo el mismo)");

        // ---- Creacion de actividades para cada personaje ----
        Actividad farmeoConan = new FarmearRecursos(conan);
        Actividad mazmorraMerlin = new Mazmorra(merlin);
        Actividad incursionValeria = new IncursionJefe(valeria);
        Actividad eventoElowen = new EventoGlobal(elowen);

        // ---- Creacion de contratos de mision ----
        ContratoMision contrato1 = new ContratoMision(conan, jugador1, farmeoConan, LocalDate.now());
        ContratoMision contrato2 = new ContratoMision(merlin, jugador2, mazmorraMerlin, LocalDate.now());
        ContratoMision contrato3 = new ContratoMision(valeria, jugador3, incursionValeria, LocalDate.now());
        ContratoMision contrato4 = new ContratoMision(elowen, jugador4, eventoElowen, LocalDate.now());

        // ---- POLIMORFISMO: lista de contratos procesados de forma generica ----
        List<ContratoMision> contratos = new ArrayList<>();
        contratos.add(contrato1);
        contratos.add(contrato2);
        contratos.add(contrato3);
        contratos.add(contrato4);

        System.out.println("\n=== Ejecucion de todas las misiones (Polimorfismo via Actividad) ===");
        for (ContratoMision c : contratos) {
            c.aceptarContrato();       // cada Actividad ejecuta SU version de iniciarMision()
            c.mostrarDetalleMision();  // cada Actividad calcula SU propia recompensa
        }

        // ---- Demostrar la sobrecarga directamente ----
        System.out.println("\n--- Prueba directa de sobrecarga (Mazmorra) ---");
        Mazmorra mazmorraDirecta = new Mazmorra(merlin);
        System.out.printf("Recompensa normal: %.2f%n", mazmorraDirecta.calcularRecompensaOropela());
        System.out.printf("Recompensa con 30%% de bonus: %.2f%n", mazmorraDirecta.calcularRecompensaOropela(0.3));
    }
}
