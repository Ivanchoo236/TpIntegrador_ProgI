
public class Jugador {

    private static final int MAX_PERSONAJES = 4;

    private String nickname;
    private String rango;
    private Personaje[] personajes;
    private int cantidadRegistrada;

    public Jugador(String nickname, String rango) {
        this.nickname = nickname;
        this.rango = rango;
        this.personajes = new Personaje[MAX_PERSONAJES];
        this.cantidadRegistrada = 0;
    }

    // ---- SOBRECARGA (overload) de registrarPersonaje ----

    // Version 1: agrega en el siguiente espacio libre
    public void registrarPersonaje(Personaje p) {
        if (cantidadRegistrada < MAX_PERSONAJES) {
            personajes[cantidadRegistrada] = p;
            cantidadRegistrada++;
            System.out.println(nickname + " registro a " + p.getNombre() + " (" + p.obtenerClase() + ")");
        } else {
            System.out.println(nickname + " ya alcanzo el maximo de personajes (" + MAX_PERSONAJES + ").");
        }
    }

    // Version 2: agrega en una posicion especifica (0 a 3)
    public void registrarPersonaje(Personaje p, int slot) {
        if (slot >= 0 && slot < MAX_PERSONAJES) {
            if (personajes[slot] == null) cantidadRegistrada++;
            personajes[slot] = p;
            System.out.println(nickname + " registro a " + p.getNombre() + " en el slot " + slot);
        } else {
            System.out.println("Slot invalido para " + nickname);
        }
    }

    public void mostrarMisPersonajes() {
        System.out.println("\n=== Personajes de " + nickname + " (Rango: " + rango + ") ===");
        for (Personaje p : personajes) {
            if (p != null) {
                p.mostrarFicha();
            }
        }
    }

    public String getNickname() { return nickname; }
    public Personaje[] getPersonajes() { return personajes; }
}
