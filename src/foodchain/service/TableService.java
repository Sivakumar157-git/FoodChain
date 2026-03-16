package foodchain.service;

import foodchain.datastructures.TableCircularQueue;

public class TableService {

    private TableCircularQueue tables;

    // constructor that accepts number of tables
    public TableService(int totalTables) {

        tables = new TableCircularQueue(totalTables);

        for(int i = 1; i <= totalTables; i++) {
            tables.addTable(i);
        }
    }

    public int assignTable() {

        int table = tables.assignTable();

        if(table == -1) {
            System.out.println("No tables available");
        }
        else {
            System.out.println("Assigned Table " + table);
        }

        return table;
    }

    public void showTables() {
        tables.displayTables();
    }
}