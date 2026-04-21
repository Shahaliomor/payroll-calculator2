package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;

public class PayrollCalculator {

    public static void main(String[] args) {

        String fileName = "src/main/resources/employees.csv";

        try {

            BufferedReader reader = new BufferedReader(new FileReader(fileName));

            String line;

            // Skip header
            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] tokens = line.split("\\|");

                int id = Integer.parseInt(tokens[0]);
                String name = tokens[1];
                double hoursWorked = Double.parseDouble(tokens[2]);
                double payRate = Double.parseDouble(tokens[3]);

                Employee emp = new Employee(id, name, hoursWorked, payRate);

                System.out.printf("ID: %d | Name: %s | Gross Pay: $%.2f%n",
                        emp.getEmployeeId(),
                        emp.getName(),
                        emp.getGrossPay());
            } // CLOSE while loop here

            reader.close();

        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        } // CLOSE try-catch here

    }
}