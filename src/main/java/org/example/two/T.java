package org.example.two;

public class T {
    private int branchNumber1;
    private int positions1;
    private int branchNumber2;
    private int positions2;

    private int branchNumber;
    private int positions;
    private String elementName;

    public T(int branchNumber1, int positions1, int branchNumber2, int positions2) {
        this.branchNumber1 = branchNumber1;
        this.positions1 = positions1;
        this.branchNumber2 = branchNumber2;
        this.positions2 = positions2;
    }

    public T(int branchNumber, int positions, String elementName) {
        this.branchNumber = branchNumber;
        this.positions = positions;
        this.elementName = elementName;
    }

    public int getBranchNumber1() {
        return branchNumber1;
    }

    public int getPositions1() {
        return positions1;
    }

    public int getBranchNumber2() {
        return branchNumber2;
    }

    public int getPositions2() {
        return positions2;
    }

    public int getBranchNumber() {
        return branchNumber;
    }

    public int getPositions() {
        return positions;
    }

    public String getElementName() {
        return elementName;
    }
}
