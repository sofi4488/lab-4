// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
   Perro perro1 = new Perro("Limon", 9, "Samoyedo");
   Gato gato1 = new Gato("Lunita", 7, true);

        System.out.println("Información del perro");
        perro1.mostrarInfo();
        perro1.hacerSonido();

        System.out.println("Información del gato");
        gato1.mostrarInfo();
        gato1.hacerSonido();
    }
}