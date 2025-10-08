package com.pluralsight;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Employee em = new Employee(1, "Matt", 41, 23.0);

        //ask the user which filename to use
        String inputFilename = ConsoleHelper.promptForString("Enter the name of the employee file to process");
        String outputFilename = ConsoleHelper.promptForString("Enter the name of the payroll file to create");




        //begin reading throughout it one line at a time


        //for each line, write a single output to the file



        //close both files








        try{
        //open the read file
        //open the write file


            FileReader fileReader = new FileReader(inputFilename);
            BufferedReader bufReader = new BufferedReader(fileReader);
            FileWriter fileWriter = new FileWriter(outputFilename);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            bufferedWriter.write("id|name|gross pay\n");


            String line;
            while((line = bufReader.readLine()) != null) {
//                System.out.println(line);
                Employee emp = makeEmployeeFromCode(line);

                bufferedWriter.write(emp.getEmployeeId() + "|" + emp.getName() + "|" + emp.getGrossPay());


//                displayEmployee(emp);
            }
                bufReader.close();
                fileReader.close();
                bufferedWriter.close();
                fileWriter.close();


        }catch(Exception e){
            System.out.println("There was an error");

        }
    }

    public static Employee makeEmployeeFromCode(String code){
        String[] parts = code.split("\\|");

        int employeeId = Integer.parseInt(parts[0]);
        String name = parts[1];
        float hoursWorked = Float.parseFloat(parts[2]);
        double payRate = Double.parseDouble(parts[3]);

        Employee emp = new Employee(employeeId, name, hoursWorked, payRate);

        return emp;
    }

    public static void displayEmployee(Employee e){
        System.out.printf("%d %s worked %.1f hours at a rate of $%.2f and earned %%.2f", e.getEmployeeId(),e.getName(),e.getHours_worked(), e.getGrossPay());

    }
}