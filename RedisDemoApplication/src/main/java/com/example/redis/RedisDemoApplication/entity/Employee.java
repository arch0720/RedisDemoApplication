package com.example.redis.RedisDemoApplication.entity;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class Employee {
    private String name;
    private double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}

 class Main{
     public static void main(String[] args) {
         List<Employee> employeeList=List.of(
             new Employee("archana",30000.0),
                 new Employee("aru",40000.0),
         new Employee("abhi",50000.0),
         new Employee("ankit",60000.0),
         new Employee("abhinav",70000.0)
         );

        for(Employee employee:employeeList){
            System.out.println(employee.getName());
            System.out.println(employee.getSalary());
        }

        employeeList.stream()
                 .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .limit(3)
                .forEach(System.out::println);




     }
}


