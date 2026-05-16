package sudokusolver;

public class SudokuGrid {
    
    /*
     * Projekt: Sudoku-Solver
     * Klasse: SudokuGrid
     * 
     * Letzte Änderung: 2005-12-12
     * 
     * Variablen:
     * - private int gridFieldsSolved;
     * - private SudokuField[][] gridFields = new SudokuField[9][9];
     * - private SudokuSubArea[] gridColumns = new SudokuSubArea[9];
     * - private SudokuSubArea[] gridRows = new SudokuSubArea[9]; 
     * - private SudokuSubArea[] gridSubGrid = new SudokuSubArea[9]; 
     * 
     * Konstruktoren:
     * - SudokuGrid ()
     * 
     * Methoden:
     * - public void printGrid()
     * - public void printGridSolved()
     * - public printGrid()
     * - public printGridSolved()
     * - public printNumberPossibleValues()
     * - public printSolvedFields()
     * - public solveGrid()
     * - public setValue(int row, int column, int value)
     * - public int getValue (int row, int column)
     * - private calculateSubAreaValue(int row, int column)
     * - private calulateSubAreaFieldNumber (int row, int column)
     * - private calulateSubAreaFieldNumberRow(int row)
     * - private calulateSubAreaFieldNumberCol-umn(int column)
     */
    
    private int gridFieldsSolved;
    private SudokuField[][] gridFields = new SudokuField[9][9];
    private SudokuSubArea[] gridColumns = new SudokuSubArea[9];
    private SudokuSubArea[] gridRows = new SudokuSubArea[9];
    private SudokuSubArea[] gridSubGrid = new SudokuSubArea[9];
    
    public SudokuGrid() {
        gridFieldsSolved = 0;
        //Erzeugung der Sub-Bereiche (Spalten, Zeilen, Sub-Felder)
        for (int i = 0; i < 9; i++) {
            gridColumns[i] = new SudokuSubArea();
            gridRows[i] = new SudokuSubArea();
            gridSubGrid[i] = new SudokuSubArea();
        }
        for (int row = 0; row < 9; row++) {
            for (int column = 0; column < 9; column++) {
                //Erzeugung der Felder
                gridFields[row][column]= new SudokuField();
                //Zuweisung des Feldes an die Sub-Bereiche (Spalte, Zeile, Sub-Feld)
                gridColumns[column].subAreaFields[row] = gridFields[row][column];
                gridRows[row].subAreaFields[column] = gridFields[row][column];
                //System.out.println (calulateSubAreaFieldNumber(row, column));
                gridSubGrid[calculateSubAreaValue(row, column)].subAreaFields[calulateSubAreaFieldNumber(row, column)] = gridFields[row][column];
            }
        }
    }
    
    public void printGrid() {
        System.out.println();
        //Ausgabe der Spalten-Nummerierung
        System.out.print("  ");
        for (int i = 0; i < 9; i++) { System.out.print(" " + i); }
        System.out.println();
        System.out.println();
        //Ausgabe der Feldwerte
        for (int j = 0; j < 9; j++) {
            //Ausgabe der Zeilen-Nummerierung
            System.out.print(j + " ");
            for (int k = 0; k < 9; k++) {
                System.out.print(" ");
                this.gridFields[j][k].printValue();
            }
            System.out.println();
        }
    }
    
    public void printGridSolved() {
        System.out.println();
	//Ausgabe der Spalten-Nummerierung
	System.out.print("  ");
	for (int i = 0; i < 9; i++) { System.out.print(" " + i); }
	System.out.println();
	System.out.println();
	//Ausgabe der Feldwerte
	for (int row = 0; row < 9; row++) {
            //Ausgabe der Zeilen-Nummerierung
            System.out.print(row + " ");
            for (int column=0; column < 9; column++) {
		System.out.print(" ");
		this.gridFields[row][column].printSolved();
            }
            System.out.println();
	}
    }
    
    public void printNumberPossibleValues() {
        System.out.println();
	//Ausgabe der Spalten-Nummerierung
	System.out.print("  ");
	for (int i = 0; i < 9; i++) { System.out.print(" " + i); }
	System.out.println();
	System.out.println();
	//Ausgabe der Feldwerte
	for (int i=0; i<9; i++){
            //Ausgabe der Zeilen-Nummerierung
            System.out.print(i + " ");
            for (int j=0; j<9; j++){
            	System.out.print(" ");
            	this.gridFields[i][j].printNumberPossibleValues();
            }
            System.out.println();
        }
    }
    
    public void printSolvedFields() {
        System.out.println();
        System.out.println("Solved Fields: " + gridFieldsSolved);
    }
    
    public void solveGrid() {
        solveGrid(50);
    }
    
    public void solveGrid(int iterations) {
        int counter = 0;
        do {
            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 9; j++) {
                    if(this.gridFields[i][j].showNumberPossibleValues() == 1 && this.gridFields[i][j].showSolved() == false ) {
                        this.setValue(i, j, this.gridFields[i][j].showPossibleValue());
                    }
                }
            }
            ++counter;
        } while (gridFieldsSolved < 81 && counter < iterations);
        System.out.println();
        System.out.println("Number of Iterations: " + counter);
    }
    
    public void setValue(int row, int column, int value) {
        gridFields[row][column].setValue(value);
	gridColumns[column].removePossibleValues(value);
	gridRows[row].removePossibleValues(value);
	gridSubGrid[calculateSubAreaValue(row, column)].removePossibleValues(value);
	//Erhöhen der gelösten Felder um 1
	++gridFieldsSolved;
    }
    
    public int getValue (int row, int column) {
        return gridFields[row][column].showValue();
    }
    
    private int calculateSubAreaValue(int row, int column) {
        /*
	 * Berechnung der SubArea-Zugehörigkeit
	 * Angabe der Spalten und Zeilen im Bereich 0-8 (nicht 1-9!!!) 
	 */
        row = row + 1;
        column = column + 1;
        int rowValue = (int) ((double) row / 3 - 0.1) + 2 * (int) ((double) row / 3 - 0.1);
        int columnValue = (int) ((double) column / 3 + 0.9);
        //Rückgabe zu welcher Sub-Area das Feld gehört
        return rowValue + columnValue - 1;
    }
    
    private int calulateSubAreaFieldNumber(int row, int column) {
        return calulateSubAreaFieldNumberRow(row) + calulateSubAreaFieldNumberColumn(column);
    }
    
    private int calulateSubAreaFieldNumberRow(int row) {
        /*
	 * Hilfsfunktion für calulateSubAreaFieldNumber (int row, int column)
	 */
        switch (row) {
            case 0: return 0;
            case 1: return 3;
            case 2: return 6;
            case 3: return 0;
            case 4: return 3;
            case 5: return 6;
            case 6: return 0;
            case 7: return 3;
            case 8: return 6;
            default: return 0;
        }
    }
    
    private int calulateSubAreaFieldNumberColumn(int column) {
        /*
	 * Hilfsfunktion für calulateSubAreaFieldNumber (int row, int column)
	 */
        switch (column) {
            case 0: return 0; 
            case 1: return 1;
            case 2: return 2;
            case 3: return 0; 
            case 4: return 1;
            case 5: return 2;
            case 6: return 0; 
            case 7: return 1;
            case 8: return 2;		
            default: return 0;
	}
    }
}
