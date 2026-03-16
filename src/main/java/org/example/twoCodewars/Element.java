package org.example.twoCodewars;

public enum Element {
    H(1, 1.0),
    B(3, 10.8),
    C(4, 12.0),
    N(3, 14.0),
    O(2, 16.0),
    F(1, 19.0),
    Mg(2, 24.3),
    P(3, 31.0),
    S(2, 32.1),
    Cl(1, 35.5),
    Br(1, 80.0);

    final int valence;
    final double weight;

    Element(int v, double w) {
        this.valence = v;
        this.weight = w;
    }
}
