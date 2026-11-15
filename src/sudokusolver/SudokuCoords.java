package sudokusolver;

public class SudokuCoords {
    private final int row;
    private final int column;
    
    public SudokuCoords(int row, int column) {
        this.row = row;
        this.column = column;
    }
    
    public int getRow() {
        return this.row;
    }
    
    public int getColumn() {
        return this.column;
    }
}
