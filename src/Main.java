import model.Persona;

public class Main {
    public static void main(String[] args) {
        Persona p1 = new Persona("Carlos", 20);

        p1.saludar();
        System.out.println(p1.mostrarDatos());
    }
}