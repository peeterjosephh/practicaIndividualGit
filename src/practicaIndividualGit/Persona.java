package practicaIndividualGit;

public class Persona {
        private String nombre;

        public Persona(String nombre) {
            this.nombre = nombre;
        }
        public void presentarse() {
            System.out.println("Hola, soy " + nombre);
        }
    }
