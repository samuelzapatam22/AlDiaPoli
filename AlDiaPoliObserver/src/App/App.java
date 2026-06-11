package App;

import Modelo.Materia;
import Modelo.Nota;
import Modelo.Semestre;

public class App {
    public static void main(String[] args) {
        Semestre semestre = new Semestre();
        Materia matematicas = new Materia("Matemáticas");
        Materia fisica = new Materia("Física");

        semestre.agregarMateria(matematicas);
        semestre.agregarMateria(fisica);

        Nota n1 = new Nota();
        Nota n2 = new Nota();
        Nota n3 = new Nota();

        matematicas.agregarNota(n1);
        matematicas.agregarNota(n2);
        fisica.agregarNota(n3);

        n1.setValor(4.5);
        n2.setValor(3.5);
        n3.setValor(5.0);
    }
}
