package com.pluralsight;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class MainMyVersion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the name of the file employee file to process:");
        String inputFilename = scanner.nextLine();

        System.out.println("Enter the name of the payroll file to create");
        String outputFilename = scanner.nextLine();

        try {
            //load the file using a "FileReader" object
            FileReader fileReader = new FileReader("payroll.csv");
            BufferedReader bufReader = new BufferedReader(fileReader);

            //file writer - write to another csv file
            FileWriter fileWriter = new FileWriter(outputFilename);
            BufferedWriter bufWriter = new BufferedWriter(fileWriter);

            //this will write the header once
            bufWriter.write("id|name|gross pay\n");

            //read each line of text
            String input;
            while((input = bufReader.readLine()) != null){
                //System.out.println(input);

                //split it into individual fields
                String[] line = input.split("\\|");

                //copt the values from the tokens array into variables
                int employeeId = Integer.parseInt(line[0]);
                String name = line[1];
                float hoursWorked = Float.parseFloat(line[2]);
                double payRate = Double.parseDouble(line[3]);

                Employee employee = new Employee(employeeId, name, hoursWorked, payRate);

//                System.out.printf("%d %s worked %.1f hours at a rate of $%.2f and earned $%.2f\n",employee.getEmployeeId(), employee.getName(), employee.getHours_worked(), employee.getPay_rate(), employee.getGrossPay());
                bufWriter.write(employee.getEmployeeId() + "|" + employee.getName() + "|" + employee.getGrossPay() + "\n");

            }
            bufReader.close();
            fileReader.close();

            bufWriter.close();
            fileWriter.close();

        } catch (Exception e) {
            System.out.println("Invalid! Try again!");

        }
    }
}