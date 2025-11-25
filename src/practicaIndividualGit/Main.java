package practicaIndividualGit;

public class Main {

    public static void main(String[] args) {
        System.out.println("Hola Mundo!");

        Saludo saludo = new Saludo();
        System.out.println(saludo.getSaludo());

        Persona p = new Persona("Juan");
        p.presentarse();
    }
}
