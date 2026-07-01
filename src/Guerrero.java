
public class Guerrero extends Personaje {

    private int fuerza;

    public Guerrero(String nombre, int nivel, String rareza, String comportamiento, int fuerza) {
        super(nombre, nivel, rareza, comportamiento);
        this.fuerza = fuerza;
    }

    @Override
    public String obtenerClase() {
        return "Guerrero";
    }

    @Override
    public void mostrarFicha() {
        super.mostrarFicha(); // reutiliza la ficha base
        System.out.println("Clase      : " + obtenerClase());
        System.out.println("Fuerza     : " + fuerza);
        System.out.println("** Blande su espada con honor **");
        System.out.println("-----------------------------");
    }
}
