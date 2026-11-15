package sudokusolver;

import java.util.HashSet;

public class SudokuField {
    private int fieldValue;
    private boolean fieldProvided;
    private boolean fieldSolved;
    private HashSet<Integer> possibleValues = new HashSet<>();
    
    public SudokuField() {
        this(0);
    }
    
    public SudokuField(int fieldValue) {
        this.fieldValue = fieldValue;
        if (this.fieldValue == 0) {
            this.fieldProvided = false;
            this.fieldSolved = false;
            for (int i = 1; i < 10; i++) {
                possibleValues.add(i);
            }
        } else {
            this.fieldProvided = true;
            this.fieldSolved = true;
            for (int i = 1; i < 10; i++) {
                if (i == fieldValue) {
                    possibleValues.add(i);
                } else {
                    possibleValues.remove(i);
                }
            }
        }
    }
    
    public int getValue() {
        return this.fieldValue;
    }
    
    public void setValue(int fieldValue) {
        this.fieldValue = fieldValue;
        this.fieldSolved = true;
    }
    
    public void unsetValue() {
        this.fieldValue = 0;
        this.fieldSolved = false;
    }
    
    public void setPossibleValue(int value) {
        this.possibleValues.add(value);
    }
    
    public void setImpossibleValue(int value) {
        this.possibleValues.remove(value);
    }
    
    public int[] getPossibleValues() {
        int[] result = new int[this.possibleValues.size()];
        int possibleValueIndex = 0;
        for (int possibleValue : this.possibleValues) {
            result[possibleValueIndex] = possibleValue;
        }
        return result;
    }
    
    public boolean isProvided() {
        return this.fieldProvided;
    }
    
    public boolean isSolved() {
        return this.fieldSolved;
    }
}
