package Modelo;
import Interfaces.Subject;


public class Nota extends Subject {
    private double valor;

    public void setValor(double valor) {
        this.valor = valor;
        notifyObservers(); 
    }

    public double getValor() {
        return valor;
    }
}
