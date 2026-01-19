
package com.acc.entity;

public class Employee {
    int id;
    String name;
    String address;
    double salary;

    public Employee(int id, String name, String address, double salary){
        super();
        this.id = id;
        this.name = name;
        this.address = address;
        this.salary = salary;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setAddress(String address) {
        this.address = address;
    }
    public String getAddress() {
        return address;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
    public double getSalary() {
        return salary;
    }
}