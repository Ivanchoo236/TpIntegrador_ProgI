
public class Mago extends Personaje {

    private int mana;

    public Mago(String nombre, int nivel, String rareza, String comportamiento, int mana) {
        super(nombre, nivel, rareza, comportamiento);
        this.mana = mana;
    }

    @Override
    public String obtenerClase() {
        return "Mago";
    }

    @Override
    public void mostrarFicha() {
        super.mostrarFicha();
        System.out.println("Clase      : " + obtenerClase());
        System.out.println("Mana       : " + mana);
        System.out.println("** Sus hechizos iluminan el campo de batalla **");
        System.out.println("-----------------------------");
    }
}
