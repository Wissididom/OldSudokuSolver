package sudokusolver;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SudokuGUI implements ActionListener {
    JFrame mainFrame;
    JPanel mainPanel, numberGridPanel, numberButtonsPanel;
    JLabel[] labelGridRow = new JLabel[10];
    JLabel[] labelGridColumn = new JLabel[10];
    JTextField[][] numberGridText = new JTextField [9][9];
    //Festlegung des Aussehen im System-Standard
    final static String LOOKANDFEEL = "System";
    
    public SudokuGUI() {
        //Erzeugung des Haupt-Containers
        JFrame mainFrame = new JFrame("Sudoku-Solver");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //Ausrichten des erzeugten Fenster (wird durch Windows gemanagt)
        mainFrame.setLocationByPlatform(true);
        //Erzeugen eines Main-Panels
        mainPanel = new JPanel(new GridLayout(0, 2));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(
        15, //top
        10, //left
        15, //bottom
        15) //right
        );
        //Erzeugen der Kontroll-Elemente
        createControls();
        //Einfügen der Kontroll-Elemente
        mainFrame.getContentPane().add(mainPanel, BorderLayout.CENTER);
        //Display the window.
        mainFrame.pack();
        mainFrame.setVisible(true);
    }
    
    private void createControls() {
        //Erzeugung eines Panels für das Zahlen-Gitter
        numberGridPanel = new JPanel(new GridLayout(10, 10));
        numberGridPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));
        mainPanel.add(numberGridPanel);
        //Erzeugen eines leeren Beschriftungsfeld
        labelGridColumn[9] = new JLabel("", SwingConstants.CENTER);
        numberGridPanel.add(labelGridColumn[9]);
        //Erzeugung der Beschriftungsfelder für die einzelnen Spalten
        for (int column = 0; column < 9; column++) {
            labelGridColumn[column] = new JLabel("" + (column + 1), SwingConstants.CENTER);
            numberGridPanel.add(labelGridColumn[column]);
        }
        for (int row = 0; row < 9; row++) {
            //Erzeugung der Beschriftungsfelder für die einzelnen Reihen
            labelGridRow[row] = new JLabel("" + (row + 1), SwingConstants.CENTER);
            numberGridPanel.add(labelGridRow[row]);
            for (int column = 0; column < 9; column++) {
                //Erzeugung der Eingabe-Felder
                numberGridText[row][column]= new JTextField(2);
                numberGridText[row][column].setToolTipText("Feld: "+ (row + 1) + "/" + (column + 1));
                //numberGridText[row][column].setSize(1);
                numberGridPanel.add(numberGridText[row][column]);
            }
        }
        //Erzeugung eines Panels für die Buttons
        numberButtonsPanel = new JPanel(new GridLayout(5, 0));
        numberButtonsPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));
        mainPanel.add(numberButtonsPanel);
        //Erzeugung der Buttons
        JButton buttonTip = new JButton("Tip");
        buttonTip.setActionCommand("tip");
        buttonTip.addActionListener(this);
        JButton buttonSolve = new JButton("Sudoku lösen");
        buttonSolve.setActionCommand("solve");
        buttonSolve.addActionListener(this);
        JButton buttonDelete = new JButton("Eingaben löschen");
        buttonDelete.setActionCommand("delete");
        buttonDelete.addActionListener(this);
        JButton buttonBeispiel = new JButton("Beispiel");
        buttonBeispiel.setActionCommand("example");
        buttonBeispiel.addActionListener(this);
        JButton buttonExit = new JButton("Schließen");
        buttonExit.setActionCommand("close");
        buttonExit.addActionListener(this);
        //Hinzufügen der Buttons zum Panel
        numberButtonsPanel.add(buttonTip);
        numberButtonsPanel.add(buttonSolve);
        numberButtonsPanel.add(buttonDelete);
        numberButtonsPanel.add(buttonBeispiel);
        numberButtonsPanel.add(buttonExit);
    }
    
    public void actionPerformed(ActionEvent event) {
        if ("tip".equals(event.getActionCommand())) {
            SudokuGrid virtualGrid = new SudokuGrid();
            //Auslösen der eingegebenen Werte in das virtuelle Grid
            for (int row = 0; row < 9; row++) {
                for (int column = 0; column < 9; column++) {
                    if (numberGridText[row][column].getText().length() == 1) {
                        virtualGrid.setValue(row, column, Integer.parseInt(numberGridText[row][column].getText()));
                    }
                }
            }
            virtualGrid.solveGrid(1);
            //Eintragen der berechneten Werte in das GUI
            for (int row = 0; row < 9; row++) {
                for (int column = 0; column < 9; column++) {
                    if (virtualGrid.getValue(row, column) != 0) {
                        numberGridText[row][column].setText("" + virtualGrid.getValue(row, column));
                    }
                }
            }
        } else if ("solve".equals(event.getActionCommand())) {
            SudokuGrid virtualGrid = new SudokuGrid();
            //Auslösen der eingegebenen Werte in das virtuelle Grid
            for (int row = 0; row < 9; row++) {
                for (int column = 0; column < 9; column++) {
                    if (numberGridText[row][column].getText().length() == 1) {
                        virtualGrid.setValue(row, column, Integer.parseInt(numberGridText[row][column].getText()));
                    }
                }
            }
            virtualGrid.solveGrid();
            //Eintragen der berechneten Werte in das GUI
            for (int row = 0; row < 9; row++) {
                for (int column = 0; column < 9; column++) {
                    if (virtualGrid.getValue(row, column) != 0) {
                        numberGridText[row][column].setText("" + virtualGrid.getValue(row, column));
                    }
                }
            }
        } else if ("delete".equals(event.getActionCommand())) {
            for (int row = 0; row < 9; row++) {
                for (int column = 0; column < 9; column++) {
                    numberGridText[row][column].setText(null);
                }
            }
        } else if ("example".equals(event.getActionCommand())) {
            //Zurücksetzen aller bisher eingegeben Felder
            for (int row = 0; row < 9; row++) {
                for (int column = 0; column < 9; column++) {
                    numberGridText[row][column].setText(null);
                }
            }
            //Eingabe der Test-Werte
            numberGridText[0][2].setText("2");
            numberGridText[0][3].setText("5");
            numberGridText[0][5].setText("9");
            numberGridText[0][6].setText("6");
            numberGridText[1][0].setText("3");
            numberGridText[1][4].setText("4");
            numberGridText[1][8].setText("2");
            numberGridText[2][2].setText("5");
            numberGridText[2][6].setText("1");
            numberGridText[3][1].setText("7");
            numberGridText[3][3].setText("3");
            numberGridText[3][4].setText("9");
            numberGridText[3][5].setText("8");
            numberGridText[3][7].setText("2");
            numberGridText[4][1].setText("3");
            numberGridText[4][7].setText("4");
            numberGridText[5][1].setText("5");
            numberGridText[5][3].setText("6");
            numberGridText[5][4].setText("2");
            numberGridText[5][5].setText("4");
            numberGridText[5][7].setText("7");
            numberGridText[6][2].setText("7");
            numberGridText[6][6].setText("4");
            numberGridText[7][0].setText("6");
            numberGridText[7][4].setText("8");
            numberGridText[7][8].setText("7");
            numberGridText[8][2].setText("1");
            numberGridText[8][3].setText("7");
            numberGridText[8][5].setText("6");
            numberGridText[8][6].setText("9");
        } else if ("close".equals(event.getActionCommand())) {
            //Beenden des Programms
            System.exit(0);
        }
    }
    
    public static void createAndShowGUI() {
        //Make sure we have nice window decorations.
        //JFrame.setDefaultLookAndFeelDecorated(true);
        SudokuGUI GUI = new SudokuGUI();
    }
    
    public static void main(String[] args) {
        //Schedule a job for the event-dispatching thread:
        //creating and showing this application's GUI.
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                createAndShowGUI();
            }
        });
    }
}
