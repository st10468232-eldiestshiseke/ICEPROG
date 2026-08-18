/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.firstice.prog;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class FirstIceProg {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Define days and bouquet types
        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        String[] bouquetTypes = {"Roses", "Tulips", "Lilies"};

        // Initialize a 2D array for sales data (7 days x 3 bouquet types)
        int[][] salesData = new int[days.length][bouquetTypes.length];

        // Input sales data from the user
        System.out.println("Enter sales data for each day and bouquet type:");
        for (int i = 0; i < days.length; i++) {
            System.out.println("\n--- " + days[i] + " ---");
            for (int j = 0; j < bouquetTypes.length; j++) {
                System.out.print("Enter sales for " + bouquetTypes[j] + ": ");
                salesData[i][j] = scanner.nextInt();
            }
        }

        // Calculate totals for bouquet types (column-wise)
        int[] bouquetTotals = new int[bouquetTypes.length];
        for (int j = 0; j < bouquetTypes.length; j++) {
            for (int i = 0; i < days.length; i++) {
                bouquetTotals[j] += salesData[i][j];
            }
        }

        // Calculate totals for days (row-wise)
        int[] dayTotals = new int[days.length];
        for (int i = 0; i < days.length; i++) {
            for (int j = 0; j < bouquetTypes.length; j++) {
                dayTotals[i] += salesData[i][j];
            }
        }

        // Calculate overall total sales
        int overallTotal = 0;
        for (int total : bouquetTotals) {
            overallTotal += total;
        }

        // Print the report header
        System.out.println("\n\n\t\tFLOWER SHOP WEEKLY SALES REPORT");
        System.out.println("===================================");

        // Print the table header
        System.out.printf("%-12s", "DAY");
        for (String bouquet : bouquetTypes) {
            System.out.printf("%-10s", bouquet);
        }
        System.out.printf("%-10s\n", "TOTAL");
        System.out.println("-----------------------------------------------");

        // Print the table rows (daily sales)
        for (int i = 0; i < days.length; i++) {
            System.out.printf("%-12s", days[i]);
            for (int j = 0; j < bouquetTypes.length; j++) {
                System.out.printf("%-10d", salesData[i][j]);
            }
            System.out.printf("%-10d\n", dayTotals[i]);
        }

        // Print the table footer (totals for bouquet types)
        System.out.println("-----------------------------------------------");
        System.out.printf("%-12s", "TOTAL");
        for (int total : bouquetTotals) {
            System.out.printf("%-10d", total);
        }
        System.out.printf("%-10d\n", overallTotal);

        // Print additional details
        System.out.println("\n---");
        for (int j = 0; j < bouquetTypes.length; j++) {
            System.out.printf("Total sales for %s: %d\n", bouquetTypes[j], bouquetTotals[j]);
        }
        System.out.printf("Overall total sales for the week: R %d\n", overallTotal);

        scanner.close();
    }
}