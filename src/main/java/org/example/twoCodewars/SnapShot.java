package org.example.twoCodewars;

import java.util.List;

public class SnapShot {
    final List<Atom> atoms;
    final List<List<Atom>> branches;
    final int idSequence;

    public SnapShot(List<Atom> atoms, List<List<Atom>> branches, int idSequence) {
        this.atoms = atoms;
        this.branches = branches;
        this.idSequence = idSequence;
    }
}
