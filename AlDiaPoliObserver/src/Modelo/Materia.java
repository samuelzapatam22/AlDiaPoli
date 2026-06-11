package Modelo;

import Interfaces.Subject;
import Interfaces.Observer;
import java.util.ArrayList;
import java.util.List;

public class Materia extends Subject implements Observer {
    private String nombre;
    private List<Nota> notas = new ArrayList<>();
    private double promedio;

    public Materia(String nombre) {
        this.nombre = nombre;
    }

    public void agregarNota(Nota nota) {
        notas.add(nota);
        nota.addObserver(this); 
    }

    @Override
    public void update() {
        double suma = 0;
        for (Nota n : notas) {
            suma += n.getValor();
        }
        promedio = suma / notas.size();
        System.out.println("Promedio actualizado de " + nombre + ": " + promedio);
        notifyObservers(); 
    }

    public double getPromedio() {
        return promedio;
    }
}
