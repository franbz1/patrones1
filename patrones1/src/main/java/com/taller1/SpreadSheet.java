package com.taller1;

public class SpreadSheet {

	private static SpreadSheet instance;

	private String name;
	private int rows;
	private int columns;
	private String[][] cells;

	private SpreadSheet(String name, int rows, int columns) {
		this.name = name;
		this.rows = rows;
		this.columns = columns;
		this.cells = new String[rows][columns];
	}

	public static synchronized SpreadSheet getInstance() {
		if (instance == null) {
			instance = new SpreadSheet("Default Sheet", 100, 26);
		}
		return instance;
	}

	public String getName() {
		return name;
	}

	public int getRows() {
		return rows;
	}

	public int getColumns() {
		return columns;
	}

	public void resize(int rows, int columns) {
		String[][] newCells = new String[rows][columns];
		int minRows = Math.min(this.rows, rows);
		int minColumns = Math.min(this.columns, columns);

		for (int r = 0; r < minRows; r++) {
			System.arraycopy(this.cells[r], 0, newCells[r], 0, minColumns);
		}

		this.rows = rows;
		this.columns = columns;
		this.cells = newCells;
	}

	public void setCell(int row, int column, String value) {
		validatePosition(row, column);
		this.cells[row][column] = value;
	}

	public String getCell(int row, int column) {
		validatePosition(row, column);
		return this.cells[row][column];
	}

	public void clear() {
		this.cells = new String[this.rows][this.columns];
	}

	private void validatePosition(int row, int column) {
		if (row < 0 || row >= rows || column < 0 || column >= columns) {
			throw new IllegalArgumentException("Cell position out of bounds: " + row + "," + column);
		}
	}

}
