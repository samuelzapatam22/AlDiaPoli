package Modelo;

import Interfaces.Observer;
import java.util.ArrayList;
import java.util.List;

public class Semestre implements Observer {
    private List<Materia> materias = new ArrayList<>();
    private double promedioGeneral;

    public void agregarMateria(Materia materia) {
        materias.add(materia);
        materia.addObserver(this); 
    }

    @Override
    public void update() {
        double suma = 0;
        for (Materia m : materias) {
            suma += m.getPromedio();
        }
        promedioGeneral = suma / materias.size();
        System.out.println("Promedio general del semestre Actualizado: " + promedioGeneral);
    }
}
