package org.example.twoCodewars;

import org.example.twoCodewars.exception.EmptyMolecule;
import org.example.twoCodewars.exception.InvalidBond;
import org.example.twoCodewars.exception.LockedMolecule;
import org.example.twoCodewars.exception.UnlockedMolecule;

import java.util.*;


public class Molecule {

    private final String name;
    private List<List<Atom>> branches = new ArrayList<>();
    private List<Atom> atoms = new ArrayList<>();
    private int idSequence = 0;
    private boolean locked = false;


    public Molecule() {
        this.name = "";
    }

    public Molecule(String name) {
        this.name = name;
    }

    private void checkLocked() {
        if (locked)
            throw new LockedMolecule();
    }

    private Atom createAtom(String symbol) {
        Atom atom = new Atom(symbol, ++idSequence);
        atoms.add(atom);
        return atom;
    }

    private void connect(Atom a1, Atom a2) {
        if (a1.equals(a2))
            throw new InvalidBond();
        if (a1.getFreeValence() < 1 ||
                a2.getFreeValence() < 1)
            throw new InvalidBond();
        a1.thisBonds.add(a2);
        a2.thisBonds.add(a1);
    }

    public String printBranches() {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < branches.size(); i++) {
            stringBuilder.append("Ветка ").append(i + 1).append(" : ");
            List<Atom> atomList = branches.get(i);
            for (Atom atom : atomList) {
                stringBuilder.append(atom).append(", ");
            }
        }
        return stringBuilder.toString();
    }

    private Atom getAtom(int position, int branchNumber) {
        if (branchNumber <= 0 || branchNumber > branches.size())
            throw new InvalidBond();
        List<Atom> branch = branches.get(branchNumber - 1);
        if (position <= 0 || position > branch.size())
            throw new InvalidBond();
        return branch.get(position - 1);
    }

    /* ================= ROLLBACK ================= */
    private SnapShot makeSnapshot() {
        Map<Atom, Atom> copyRollMap = new HashMap<>();
        for (Atom oldAtom : atoms) {
            Atom copyAtom = new Atom(oldAtom.element, oldAtom.id);
            copyRollMap.put(oldAtom, copyAtom);
        }
        for (Atom oldAtom : atoms) {
            Atom newAtom = copyRollMap.get(oldAtom);
            for (Atom bondAtom : oldAtom.thisBonds) {
                newAtom.thisBonds.add(copyRollMap.get(bondAtom));
            }
        }
        List<Atom> copyAtoms = new ArrayList<>();
        for (Atom oldAtom : atoms) {
            copyAtoms.add(copyRollMap.get(oldAtom));
        }
        List<List<Atom>> copyBranches = new ArrayList<>();
        for (List<Atom> branch : branches) {
            List<Atom> copyBranch = new ArrayList<>();
            for (Atom oldAtom : branch) {
                copyBranch.add(copyRollMap.get(oldAtom));
            }
            copyBranches.add(copyBranch);
        }
        return new SnapShot(copyAtoms, copyBranches, idSequence);
    }

    public void rollBack(SnapShot snap) {
        atoms = snap.atoms;
        branches = new ArrayList<>();
        for (List<Atom> branch : snap.branches) {
            branches.add(new ArrayList<>(branch));
        }
        idSequence = snap.idSequence;
    }

    /* ================= BRANCHER ================= */

    public Molecule brancher(int... sizes) {
        checkLocked();
        SnapShot snap = makeSnapshot();
        try {
            for (int size : sizes) {
                List<Atom> branch = new ArrayList<>();
                Atom prev = null;
                for (int i = 0; i < size; i++) {
                    Atom carbon = createAtom("C");
                    branch.add(carbon);
                    if (prev != null)
                        connect(prev, carbon);
                    prev = carbon;
                }
                branches.add(branch);
            }
        } catch (Exception e) {
            rollBack(snap);
            throw new InvalidBond();
        }
        return this;
    }

    /* ================= BOUNDER ================= */

    public Molecule bounder(T... arr) {
        checkLocked();
        for (T b : arr) {
            SnapShot snap = makeSnapshot();
            try {
                Atom a1 = getAtom(b.c1, b.b1);
                Atom a2 = getAtom(b.c2, b.b2);
                if (a1.equals(a2))
                    throw new InvalidBond();
                if (a1.getFreeValence() < 1 ||
                        a2.getFreeValence() < 1)
                    throw new InvalidBond();
                connect(a1, a2);
            } catch (Exception e) {
                rollBack(snap);
                throw e;
            }
        }
        return this;
    }

    /* ================= MUTATE ================= */

    public Molecule mutate(T... arr) {
        checkLocked();
        for (T t : arr) {
            SnapShot snap = makeSnapshot();
            try {
                Atom parentAtom = getAtom(t.nc, t.nb);
                Element newElement = Element.valueOf(t.elt);
                if (parentAtom.thisBonds.size() > newElement.valence)
                    throw new InvalidBond();
                Atom newAtom = new Atom(t.elt, parentAtom.id);
                newAtom.thisBonds.addAll(parentAtom.thisBonds);
                replaceInBranch(parentAtom, newAtom);
                for (Atom neighbor : newAtom.thisBonds) {
                    neighbor.thisBonds.remove(parentAtom);
                    neighbor.thisBonds.add(newAtom);
                }
                int index = atoms.indexOf(parentAtom);
                atoms.set(index, newAtom);
            } catch (Exception e) {
                rollBack(snap);
                throw e;
            }
        }
        return this;
    }

    private void replaceInBranch(Atom parentAtom, Atom newAtom) {
        for (List<Atom> branch : branches) {
            int index = branch.indexOf(parentAtom);
            if (index != -1) {
                branch.set(index, newAtom);
                return;
            }
        }
    }
    /* ================= ADD ================= */

    public Molecule add(T... arr) {
        checkLocked();
        for (T t : arr) {
            SnapShot snap = makeSnapshot();
            try {
                if (t.nb > branches.size() || t.nc > branches.get(t.nb - 1).size())
                    throw new InvalidBond();
                Atom parent = getAtom(t.nc, t.nb);
                if (parent.getFreeValence() < 1 ||
                        Element.valueOf(t.elt).valence < 1)
                    throw new InvalidBond();
                Atom newAtom = createAtom(t.elt);
                connect(parent, newAtom);
            } catch (Exception e) {
                rollBack(snap);
                throw e;
            }
        }
        return this;
    }

    public Molecule addChaining(int position, int branchNumber, String... elements) {
        checkLocked();
        SnapShot snap = makeSnapshot();
        try {
            Atom parent = getAtom(position, branchNumber);
            Atom current = parent;
            for (String nameElement : elements) {
                Atom newAtom = createAtom(nameElement);
                if (current.getFreeValence() < 1 ||
                        newAtom.getFreeValence() < 1) {
                    throw new InvalidBond();
                }
                connect(current, newAtom);
                current = newAtom;  // рухаємо current
            }
        } catch (Exception e) {
            rollBack(snap);
            throw e;
        }
        return this;
    }

    /* ================= UNLOCK ================= */

    public Molecule unlock() {
        if (!locked)
            throw new UnlockedMolecule();
        atoms.removeIf(a -> a.element.equals("H"));  //із атомс H
        for (Atom atom : atoms) {                         // із посилань
            atom.thisBonds.removeIf(b -> b.element.equals("H"));
        }
        for (List<Atom> branch : branches) {              // із гілок
            branch.removeIf(a -> a.element.equals("H"));
        }
        branches.removeIf(List::isEmpty);  //видалення пустих гілок
        if (branches.isEmpty() || atoms.isEmpty()) //якщо щось пусте
            throw new EmptyMolecule();
        int id = 1;
        for (Atom atom : atoms) {
            atom.id = id++;
        }
        idSequence = atoms.size();
        locked = false;
        return this;
    }

    /* ================= CLOSER ================= */

    public Molecule closer() {
        checkLocked();
        addHydrogen();
        locked = true;
        return this;
    }

    private void addHydrogen() {
        List<Atom> snapshot = new ArrayList<>(atoms);
        for (Atom atom : snapshot) {
            int free = atom.getFreeValence();
            if (free < 0) throw new InvalidBond();
            if (free > 0) {
                for (int i = 0; i < free; i++) {
                    Atom hydrogen = createAtom("H");
                    connect(atom, hydrogen);
                }
            }
        }
    }

    /* ================= GETTERS ================= */

    public List<Atom> getAtoms() {
        return atoms;
    }
    public String getName() {
        return name;
    }

    /* ================= FORMULA ================= */

    public String getFormula() {
        if (!locked) throw new UnlockedMolecule();
        Map<String, Integer> count = new HashMap<>();
        for (Atom atom : atoms)
            count.merge(atom.element, 1, Integer::sum);
        List<String> keys = new ArrayList<>(count.keySet());
        Collections.sort(keys);
        List<String> sortElement = new ArrayList<>();
        if (keys.remove("C"))
            sortElement.add("C");
        if (keys.remove("H"))
            sortElement.add("H");
        if (keys.remove("O"))
            sortElement.add("O");
        sortElement.addAll(keys);
        StringBuilder sb = new StringBuilder();
        for (String k : sortElement) {
            sb.append(k);
            if (count.get(k) > 1)
                sb.append(count.get(k));
        }
        return sb.toString();
    }

    /* ================= MOLECULAR WEIGHT ================= */

    public double getMolecularWeight() {
        if (!locked) throw new UnlockedMolecule();
        return atoms.stream()
                .mapToDouble(a -> Element.valueOf(a.element).weight)
                .sum();
    }


}
