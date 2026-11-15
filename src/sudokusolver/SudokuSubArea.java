package sudokusolver;

import java.util.HashSet;
import java.util.Set;

public class SudokuSubArea {
    private final SudokuField[] subAreaFields;
    private final SubAreaType subAreaType;
    
    public SudokuSubArea(SubAreaType type) {
        subAreaFields = new SudokuField[9];
        subAreaType = type;
    }
    
    public SubAreaType getSubAreaType() {
        return this.subAreaType;
    }
    
    public SudokuField[] getSubAreaFields() {
        return this.subAreaFields;
    }
    
    public int[] getPossibleValues() {
        Set<Integer> possibleValues = new HashSet<>();
        for (int i = 1; i < 10; i++) {
            possibleValues.add(i);
        }
        for (SudokuField field : subAreaFields) {
            if (field.isSolved()) possibleValues.remove(field.getValue());
        }
        int[] result = new int[possibleValues.size()];
        int i = 0;
        for (Integer possibleValue : possibleValues) {
            result[i++] = possibleValue;
        }
        return result;
    }
    
    public boolean isSolved() {
        int solvedCount = 0;
        for (SudokuField field : subAreaFields) {
            if (field.isSolved()) solvedCount++;
        }
        return solvedCount == 9;
    }
}
