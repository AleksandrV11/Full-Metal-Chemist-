package org.example.twoCodewars;

import java.util.*;
import java.util.stream.Collectors;

public class Atom {

    public int id;
    public String element;

    List<Atom> thisBonds = new ArrayList<>();

    public Atom(String element, int id) {
        this.element = element;
        this.id = id;
    }

    @Override
    public int hashCode() {
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof Atom a)
            return this.id == a.id;
        return false;
    }

    @Override
    public String toString() {

        if (thisBonds.isEmpty()) {
            return "Atom(" + element + "." + id + ")";
        }
        List<Atom> sorted = thisBonds.stream()
                .sorted(Comparator
                        .comparingInt((Atom a) -> getRank(a.element))
                        .thenComparing(a -> a.element)
                        .thenComparingInt(a -> a.id))
                .toList();
        List<String> parts = new ArrayList<>();
        for (Atom a : sorted) {
            if (a.element.equals("H")) {
                parts.add("H");
            } else {
                parts.add(a.element + a.id);
            }
        }
        return "Atom(" + element + "." + id + ": "
                + String.join(",", parts) + ")";
    }

    public int getFreeValence() {
        return Element.valueOf(this.element).valence - this.thisBonds.size();
    }

    private int getRank(String element) {

        return switch (element) {
            case "C" -> 1;
            case "O" -> 2;
            case "H" -> 4;
            default -> 3; // Br, S, N, B, Cl, Na...
        };
    }
}

