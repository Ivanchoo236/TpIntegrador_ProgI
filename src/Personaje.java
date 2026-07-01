
public abstract class Personaje {

    // Contador estatico para generar IDs unicos automaticamente
    private static int contadorGlobal = 0;

    protected String nombre;
    protected int nivel;
    protected String rareza;
    protected String comportamiento;
    protected final String idUnico; // final -> no se puede reasignar

    public Personaje(String nombre, int nivel, String rareza, String comportamiento) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.rareza = rareza;
        this.comportamiento = comportamiento;
        contadorGlobal++;
        this.idUnico = "PERS-" + contadorGlobal; // se asigna UNA sola vez
    }

    public void mostrarFicha() {
        System.out.println("---- Ficha de Personaje ----");
        System.out.println("ID Unico   : " + idUnico);
        System.out.println("Nombre     : " + nombre);
        System.out.println("Nivel      : " + nivel);
        System.out.println("Rareza     : " + rareza);
        System.out.println("Comport.   : " + comportamiento);
    }

    public abstract String obtenerClase();

    public int getNivel() { return nivel; }
    public String getNombre() { return nombre; }
    public String getIdUnico() { return idUnico; }
}
