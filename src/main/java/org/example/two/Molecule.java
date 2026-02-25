package org.example.two;

import java.util.*;
import java.util.stream.Collectors;

public class Molecule {
    private final String name;
    private final List<List<Atom>> branches = new ArrayList<>();
    private final List<Atom> atoms = new ArrayList<>();

    private boolean locked = false;
    private int atomIdSequence = 1;

    public Molecule(String name) {
        this.name = name;
    }

    public Molecule brancher(int... sizes) {
        checkLocked();
        for (int size : sizes) {
            List<Atom> branch = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                Atom atom = new Atom(generatedAtomID(), Element.C);
                branch.add(atom);
                atoms.add(atom);
            }
            for (int i = 0; i < branch.size() - 1; i++) {
                branch.get(i).connectionWith(branch.get(i + 1));
            }
            branches.add(branch);
        }
        return this;
    }

    public Molecule bounder(T... bonds) {
        checkLocked();
        for (T bond : bonds) {
            Atom a1 = getAtom(bond.getBranchNumber1(), bond.getPositions1());
            Atom a2 = getAtom(bond.getBranchNumber2(), bond.getPositions2());
            a1.connectionWith(a2);
        }
        return this;
    }

    public Molecule mutate(T... mutations) {
        checkLocked();
        for (T bond : mutations) {
            Atom oldAtom = getAtom(bond.getBranchNumber(), bond.getPositions());
            oldAtom.setElement(Element.valueOf(bond.getElementName()));
        }
        return this;
    }

    public Molecule addAtom(T... additions) {
        checkLocked();
        for (T bond : additions) {
            Atom parentAtom = getAtom(bond.getBranchNumber(), bond.getPositions());
            if (parentAtom.getFreeValence() <= 0) {
                throw new IllegalStateException("Valence exceeded");
            }
            Atom newAtom = new Atom(generatedAtomID(), Element.valueOf(bond.getElementName()));
            parentAtom.connectionWith(newAtom);
            atoms.add(newAtom);
            int branchIndex = bond.getBranchNumber() - 1;
            int positionsIndex = bond.getPositions();
            branches.get(branchIndex).add(positionsIndex, newAtom);
        }
        return this;
    }

    public Molecule closer() {
        List<Atom> originalAtoms = new ArrayList<>(atoms);
        for (Atom atom : originalAtoms) {
            if (atom.getFreeValence() <= 0) {
                continue;
            }
            Atom atomHydrogen = new Atom(generatedAtomID(), Element.H);
            atom.connectionWith(atomHydrogen);
            atoms.add(atomHydrogen);
            List<Integer> listIndex = getIndexes(atom);
            if (!listIndex.isEmpty()) {
                branches.get(listIndex.get(0)).add(listIndex.get(1), atomHydrogen);
            }
        }
        locked = true;
        return this;
    }

    public String getFormula() {
        Map<String, Integer> mapFormula = new HashMap<>();
        for (Atom atom : atoms) {
            mapFormula.put(atom.getSymbol(), mapFormula.getOrDefault(atom.getSymbol(), 0) + 1);
        }
        Set<String> baseAtom = new TreeSet<>(mapFormula.keySet());
        List<String> namesAtom = new ArrayList<>();

        if (baseAtom.remove("C")) namesAtom.add("C");
        if (baseAtom.remove("H")) namesAtom.add("H");
        namesAtom.addAll(baseAtom);

        StringBuilder formula = new StringBuilder();
        for (String name : namesAtom) {
            int count = mapFormula.get(name);
            formula.append(name);
            if (count > 1) {
                formula.append(count);
            }
        }
        return formula.toString();
    }

    public List<Integer> getIndexes(Atom atom) {
        List<Integer> index = new ArrayList<>();
        for (int i = 0; i < branches.size(); i++) {
            List<Atom> branch = branches.get(i);
            for (int j = 0; j < branch.size(); j++) {
                if (branch.get(j).equals(atom)) {
                    index.add(i);
                    index.add(j);
                }
            }
        }
        return index;
    }

    private Atom getAtom(int branchNumber, int positions) {
        return branches.get(branchNumber - 1).get(positions - 1);
    }

    public List<Atom> getAtoms() {
        return Collections.unmodifiableList(atoms);
    }

    public int generatedAtomID() {
        return atomIdSequence++;
    }

    public void checkLocked() {
        if (locked) {
            throw new IllegalStateException("Molecule is locked");
        }
    }

    public double getMolecularWeight() {
        if (atoms == null || atoms.isEmpty()) return 0;
        return atoms.stream()
                .mapToDouble(Atom::getAtomicWeight)
                .sum();
    }

    public String getName() {
        return name;
    }
}
