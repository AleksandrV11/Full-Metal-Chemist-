package org.example.two;

import java.util.ArrayList;
import java.util.List;

public class Atom {
    final int ID;
    private Element element;
    private List<Atom> connections;

    public Atom(int ID, Element element) {
        this.ID = ID;
        this.element = element;
        this.connections = new ArrayList<>();
    }

    public int getValence() { // МАХ кількість звязків
        return element.valence;
    }

    public int getFreeValence() {  // кількість вільних зв'язків
        return getValence() - connectionsUsed();
    }

    public int connectionsUsed() { // зайняті зв'язки
        return connections.size();
    }

    public String getSymbol() { // назва елемента
        return element.name();
    }

    public void setElement(Element element) {
        this.element = element;
    }

    public void connectionWith(Atom other) {
        if (getFreeValence() <= 0 || other.getFreeValence() <= 0) {
            throw new IllegalStateException("Valence exceeded");
        }
        if (this == other) {
            throw new IllegalArgumentException("Atom cannot bond with itself");
        }
        connections.add(other);
        other.connections.add(this);
    }

    public double getAtomicWeight() {  // атомна маса
        return element.atomicWeight;
    }

    @Override
    public String toString() {
        return "Atom{" + getSymbol() + " , " + ID + '}';
    }
}
