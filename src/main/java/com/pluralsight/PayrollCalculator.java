package com.pluralsight;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;
import java.io.IOException;

public class PayrollCalculator {
    public static void main(String[] args){
        String fileName = "employees.csv";
        Scanner scanner = new Scanner(System.in);

        //input files and output files
        System.out.print("Hello. Enter the name of the employee file to continue: ");
        String inputFile = scanner.nextLine();

        System.out.print("Enter the name of the payroll file to create: ");
        String outputFile = scanner.nextLine();

        try{
            BufferedReader bufreader = new BufferedReader(new FileReader(fileName));
            BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile));

            String line;

            //using writer for the first time
            writer.write("id|name|gross pay");
            writer.newLine();

            while ((line = bufreader.readLine()) != null){
                if(line.startsWith("id")){
                    continue;
                }
                String[] tokens = line.split("\\|");

                int id = Integer.parseInt(tokens[0]);
                String name = tokens[1];
                double hours = Double.parseDouble(tokens[2]);
                double rate = Double.parseDouble(tokens[3]);

                //object
                Employee emp = new Employee(id, name, hours, rate);

                writer.write(emp.getGrossPay() + "|" + emp.getName() + "|" + String.format("%.2f", emp.getGrossPay()));
                writer.newLine();

            }
            bufreader.close();
            writer.close();

            System.out.println("Payroll file created successfully: " + outputFile);
        }
        catch (IOException e){
            System.out.println("Error for reading the file.");
        }
    }
}
