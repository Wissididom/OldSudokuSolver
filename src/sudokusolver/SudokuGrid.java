package sudokusolver;

public class SudokuGrid {
    private SudokuField[][] gridFields = new SudokuField[9][9];
    private SudokuSubArea[] gridColumns = new SudokuSubArea[9];
    private SudokuSubArea[] gridRows = new SudokuSubArea[9];
    private SudokuSubArea[] gridSubGrids = new SudokuSubArea[9];
    
    public SudokuGrid() {
        for (int i = 0; i < 9; i++) {
            gridColumns[i] = new SudokuSubArea(SubAreaType.Column);
            gridRows[i] = new SudokuSubArea(SubAreaType.Row);
            gridSubGrids[i] = new SudokuSubArea(SubAreaType.SubGrid);
        }
        for (int row = 0; row < 9; row++) {
            for (int column = 0; column < 9; column++) {
                gridFields[row][column]= new SudokuField();
                gridColumns[column].getSubAreaFields()[row] = gridFields[row][column];
                gridRows[row].getSubAreaFields()[column] = gridFields[row][column];
                int subGridIndex = getSubGridIndex(row, column);
                int fieldIndexInSubGrid = getSubGridFieldIndex(row, column);
                gridSubGrids[subGridIndex].getSubAreaFields()[fieldIndexInSubGrid] = gridFields[row][column];
            }
        }
    }
    
    private SudokuCoords getSubGridCoords(int row, int column) {
        /*if (row == 0 || row == 1 || row == 2) {
            if (column == 0 || column == 1 || column == 2) return new SudokuCoords(0, 0);
            if (column == 3 || column == 4 || column == 5) return new SudokuCoords(0, 1);
            if (column == 6 || column == 7 || column == 8) return new SudokuCoords(0, 2);
        }
        if (row == 3 || row == 4 || row == 5) {
            if (column == 0 || column == 1 || column == 2) return new SudokuCoords(1, 0);
            if (column == 3 || column == 4 || column == 5) return new SudokuCoords(1, 1);
            if (column == 6 || column == 7 || column == 8) return new SudokuCoords(1, 2);
        }
        if (row == 6 || row == 7 || row == 8) {
            if (column == 0 || column == 1 || column == 2) return new SudokuCoords(2, 0);
            if (column == 3 || column == 4 || column == 5) return new SudokuCoords(2, 1);
            if (column == 6 || column == 7 || column == 8) return new SudokuCoords(2, 2);
        }
        return null;*/
        return new SudokuCoords(row / 3, column / 3);
    }
    
    private int getSubGridIndex(int row, int column) {
        /*if (row == 0 || row == 1 || row == 2) {
            if (column == 0 || column == 1 || column == 2) return 0;
            if (column == 3 || column == 4 || column == 5) return 1;
            if (column == 6 || column == 7 || column == 8) return 2;
        }
        if (row == 3 || row == 4 || row == 5) {
            if (column == 0 || column == 1 || column == 2) return 3;
            if (column == 3 || column == 4 || column == 5) return 4;
            if (column == 6 || column == 7 || column == 8) return 5;
        }
        if (row == 6 || row == 7 || row == 8) {
            if (column == 0 || column == 1 || column == 2) return 6;
            if (column == 3 || column == 4 || column == 5) return 7;
            if (column == 6 || column == 7 || column == 8) return 8;
        }
        return -1;*/
        return (row / 3) * 3 + (column / 3);
    }
    
    private int getSubGridFieldIndex(int row, int column) {
        /*if (row == 0 || row == 3 || row == 6) {
            if (column == 0 || column == 3 || column == 6) return 0;
            if (column == 1 || column == 4 || column == 7) return 1;
            if (column == 2 || column == 5 || column == 8) return 2;
        }
        if (row == 1 || row == 4 || row == 7) {
            if (column == 0 || column == 3 || column == 6) return 3;
            if (column == 1 || column == 4 || column == 7) return 4;
            if (column == 2 || column == 5 || column == 8) return 5;
        }
        if (row == 2 || row == 5 || row == 8) {
            if (column == 0 || column == 3 || column == 6) return 6;
            if (column == 1 || column == 4 || column == 7) return 7;
            if (column == 2 || column == 5 || column == 8) return 8;
        }
        return -1;*/
        return (row % 3) * 3 + (column % 3);
    }
    
    private SudokuSubArea[] getAffectedSubAreasByField(int row, int column) {
        SudokuSubArea affectedColumn = gridColumns[column];
        SudokuSubArea affectedRow = gridRows[row];
        int subAreaIndex = getSubGridIndex(row, column);
        SudokuSubArea affectedSubGrid = gridSubGrids[subAreaIndex];
        return new SudokuSubArea[] {
            affectedColumn,
            affectedRow,
            affectedSubGrid
        };
    }
    
    private SudokuSubArea[] getAffectedSubAreasByField(SudokuCoords coords) {
        return getAffectedSubAreasByField(coords.getRow(), coords.getColumn());
    }
    
    public int getValue (int row, int column) {
        return gridFields[row][column].getValue();
    }
    
    public int getValue (SudokuCoords coords) {
        return getValue(coords.getRow(), coords.getColumn());
    }
    
    public void setValue (int row, int column, int value) {
        gridFields[row][column].setValue(value);
    }
    
    public void setValue (SudokuCoords coords, int value) {
        setValue(coords.getRow(), coords.getColumn(), value);
    }
    
    private void updatePossibleValues() {
        for (int row = 0; row < gridFields.length; row++) {
            for (int column = 0; column < gridFields[row].length; column++) {
                SudokuField field = gridFields[row][column];
                SudokuSubArea[] affectedSubAreas = getAffectedSubAreasByField(row, column);
                for (SudokuSubArea affectedSubArea : affectedSubAreas) {
                    SudokuField[] subAreaFields = affectedSubArea.getSubAreaFields();
                    for (SudokuField subAreaField : subAreaFields) {
                        int subAreaFieldValue = subAreaField.getValue();
                        if (subAreaFieldValue != 0) field.setImpossibleValue(subAreaFieldValue);
                    }
                }
            }
        }
    }
    
    public void solveGrid(int iterations) {
        if (iterations < 0) {
            throw new IllegalArgumentException("Iterations cannot be negative");
        }
        int solvedFields = 0;
        while (iterations == 0 || solvedFields < iterations) {
            updatePossibleValues();
            boolean changed = false;
            for (int row = 0; row < gridFields.length && !changed; row++) {
                for (int column = 0; column < gridFields[row].length; column++) {
                    SudokuField field = gridFields[row][column];
                    if (field.isSolved()) continue;
                    int[] possibleValues = field.getPossibleValues();
                    if (possibleValues.length == 0) {
                        throw new IllegalStateException("No possible values as [" + row + ", " + column + "]");
                    }
                    if (possibleValues.length == 1) {
                        field.setValue(possibleValues[0]);
                        solvedFields++;
                        changed = true;
                        break;
                    }
                }
            }
            // No more fields can be solved using the current technique.
            if (!changed) break;
        };
        /*// Print result
        for (int row = 0; row < gridFields.length; row++) {
            for (int column = 0; column < gridFields[row].length; column++) {
                SudokuField field = gridFields[row][column];
                int possibleValues = 0;
                for (int fieldValue : field.getPossibleValues()) {
                    System.out.print("[" + fieldValue + "]");
                    possibleValues++;
                }
                if (possibleValues == 1) System.out.print("*");
                System.out.print(field.getValue());
                System.out.print("|");
            }
            System.out.println();
        }*/
    }
    
    public void solveGrid() {
        solveGrid(0);
    }
}
