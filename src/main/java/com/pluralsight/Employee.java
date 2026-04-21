package com.pluralsight;

public class Employee {
    // assigning
    int employeeId;
    String name;
    double hoursWorked;
    double payRate;

    public Employee(int employeeId, String name, double hoursWorked, double payRate){
        this.employeeId = employeeId;
        this.name = name;
        this.hoursWorked = hoursWorked;
        this.payRate = payRate;
    }
    public int getEmployeeId(){
        return employeeId;
    }
    public String getName(){
        return name;
    }
    public double getHoursWorked(){
        return hoursWorked;
    }
    // has no returns
    public void setHoursWorked(double hoursWorked){
        this.hoursWorked = hoursWorked;
    }

    public double getPayRate() {
        return payRate;
    }
    // has no returns
    public void setPayRate(double payRate){
        this.payRate = payRate;
    }
    public double getGrossPay(){
        return hoursWorked * payRate;
    }
}
