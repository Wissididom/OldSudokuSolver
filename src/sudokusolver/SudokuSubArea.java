package sudokusolver;

public class SudokuSubArea {
    
    /*
     * Projekt: Sudoku-Solver
     * Klasse: SudokuSubArea
     * 
     * Letzte Änderung: 2005-12-12
     * 
     * Variablen:
     * - subAreaSolved
     * - public subAreaFields
     * 
     * Konstruktoren:
     * - SudokuSubArea()
     * 
     * Methoden:
     * - public removePossibleValues(int value)
     */
    
    private boolean subAreaSolved;
    public SudokuField[] subAreaFields;
    
    SudokuSubArea() {
        subAreaSolved = true;
        subAreaFields = new SudokuField[9];
    }
    
    public void removePossibleValues(int value) {
        for (int i = 0; i < 9; i++) {
            if (subAreaFields[i].showSolved() == false) {
                subAreaFields[i].removePossibleValue(value);
            }
        }
    }
}
