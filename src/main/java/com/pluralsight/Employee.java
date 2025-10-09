package com.pluralsight;

public class Employee {
    private int employeeId;
    private String name;
    private float hours_worked;
    private Double pay_rate;

    public Employee(int employeeId, String name, float hours_worked, Double pay_rate) {
        this.employeeId = employeeId;
        this.name = name;
        this.hours_worked = hours_worked;
        this.pay_rate = pay_rate;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getHours_worked() {
        return hours_worked;
    }

    public void setHours_worked(float hours_worked) {
        this.hours_worked = hours_worked;
    }

    public Double getPay_rate() {
        return pay_rate;
    }

    public void setPay_rate(Double pay_rate) {
        this.pay_rate = pay_rate;
    }

    public double getGrossPay(){
        if (hours_worked > 40){
            return (40 * pay_rate) + ((hours_worked - 40) * pay_rate * 1.5);
        }
        else{
            return hours_worked * pay_rate;
        }
    }
}
