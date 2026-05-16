package sudokusolver;

import java.util.*;

public class SudokuField {
    
    /*
     * Projekt: Sudoku-Solver
     * Klasse: SudokoField
     * 
     * Letzte Änderung: 2005-12-12
     * 
     * Variablen:
     * - private int fieldValue;
     * - private boolean fieldSolved;
     * - private int fieldCalculated;
     * - private List fieldPossibleValues = new LinkedList();
     * 
     * Konstruktoren:
     * - SudokuField()
     * - SudokuField(int fieldValue)
     * 
     * Methoden:
     * - public void setValue(int fieldValue)
     * - public removePossibleValue(int possibleValue)
     * 
     * - public int showValue()
     * - public void printValue()
     * - public boolean showSolved()
     * - public void printSolved()
     * - public int showNumberPossibleValues()
     * - public void printNumberPossibleValues()
     * - public int showPossibleValue()
     */
    
    private int fieldValue;
    private boolean fieldSolved;
    private int fieldCalculated;
    private List fieldPossibleValues = new LinkedList();
    
    public SudokuField() {
        this(0);
    }
    
    public SudokuField(int fieldValue) {
        this.fieldValue = fieldValue;
        this.fieldCalculated = 0;
        //Setzt die Angabe ob das Feld gelöst ist auf wahr, falls "fieldValue" nicht null ist
        if (this.fieldValue == 0) {
            this.fieldSolved = false;
            for (int i = 1; i < 10; i++) { fieldPossibleValues.add(new Integer(i)); }
        } else {
            this.fieldSolved = true;
            fieldPossibleValues.add(new Integer(fieldValue));
        }
    }
    
    public void setValue (int fieldValue) {
        this.fieldValue = fieldValue;
        this.fieldSolved = true;
        boolean fieldValueFound = false;
        //Löschen aller Werte, die nicht mehr möglichen Werte
        do {
            if (fieldValueFound == false) {
                if (fieldValue == ((Integer) fieldPossibleValues.get(0)).intValue()) {
                    fieldValueFound = true;
                } else {
                    fieldPossibleValues.remove(0);
                }
            } else {
                fieldPossibleValues.remove(1);
            }
        } while (fieldPossibleValues.size() > 1);
    }
    
    public void removePossibleValue(int possibleValue) {
        int counter = 0;
        do {
            if (possibleValue == ((Integer) fieldPossibleValues.get(counter)).intValue()) {
                fieldPossibleValues.remove(counter);
            }
        } while (counter < fieldPossibleValues.size());
    }
    
    public int showValue() {
        return this.fieldValue;
    }
    
    public void printValue() {
        System.out.print(this.fieldValue);
    }
    
    public boolean showSolved() {
        return this.fieldSolved;
    }
    
    public void printSolved() {
        if (this.fieldSolved == true) {
            System.out.print("j");
        } else {
            System.out.print("n");
        }
    }
    
    public int showNumberPossibleValues() {
        return this.fieldPossibleValues.size();
    }
    
    public void printNumberPossibleValues() {
        System.out.print(this.fieldPossibleValues.size());
    }
    
    public int showPossibleValue() {
        if (this.showNumberPossibleValues() == 1) {
            return ((Integer) fieldPossibleValues.get(0)).intValue();
        } else {
            return 0;
        }
    }
}
