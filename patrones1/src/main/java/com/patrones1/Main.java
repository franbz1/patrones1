package com.patrones1;

import com.taller1.SpreadSheet;

public class Main {
    public static void main(String[] args) {
        SpreadSheet sheetA = SpreadSheet.getInstance();
        SpreadSheet sheetB = SpreadSheet.getInstance();

        System.out.println("Same instance: " + (sheetA == sheetB));
        System.out.println("Name: " + sheetA.getName());
        System.out.println("Size: " + sheetA.getRows() + "x" + sheetA.getColumns());

        sheetA.setCell(0, 0, "A1");
        sheetA.setCell(0, 1, "B1");
        System.out.println("Cell A1: " + sheetB.getCell(0, 0));
        System.out.println("Cell B1: " + sheetB.getCell(0, 1));

        sheetA.resize(200, 50);
        System.out.println("Updated size from sheetB: " + sheetB.getRows() + "x" + sheetB.getColumns());
        System.out.println("Cell A1 after resize: " + sheetB.getCell(0, 0));

        sheetA.clear();
        System.out.println("Cell A1 after clear: " + sheetB.getCell(0, 0));
    }
}