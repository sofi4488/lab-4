public class Perro extends Mascota{
    private String raza;

    public Perro (String nombre, int edad, String raza){
        super (nombre, edad);
        this.raza = raza;
    }

    @Override
    public void hacerSonido() {
        System.out.println("Guau Guau");
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Raza: " + raza);
    }
}
