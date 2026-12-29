package com.xworkz.info.runner;

import com.xworkz.info.dto.EmployeeDTO;
import com.xworkz.info.gender.Gender;

import java.util.ArrayList;
import java.util.List;

public class EmployeeRunner {

    public static void main(String[] args) {
        List<EmployeeDTO> list = new ArrayList<>();

        list.add(new EmployeeDTO(101,"sneha","H,L", Gender.FEMALE,21,2026,50000));
        list.add(new EmployeeDTO(102,"komala","H,L", Gender.FEMALE,23,2026,45000));
        list.add(new EmployeeDTO(103,"pradeep","GA", Gender.MALE,24,2026,45000));
        list.add(new EmployeeDTO(104,"Dileep","TR", Gender.MALE,25,2026,150000));
        list.add(new EmployeeDTO(105,"Honnesh","Gowda", Gender.MALE,31,2026,250000));
        list.add(new EmployeeDTO(106,"meena","NH", Gender.FEMALE,51,2016,40000));
        list.add(new EmployeeDTO(107,"Bhuvana","BN", Gender.FEMALE,31,2026,30000));
        list.add(new EmployeeDTO(108,"shreedhar","P", Gender.MALE,45,2018,55000));
        list.add(new EmployeeDTO(109,"kusuma","MN", Gender.FEMALE,23,2025,59000));
        list.add(new EmployeeDTO(110,"parichith","S", Gender.MALE,45,2024,60000));
        list.add(new EmployeeDTO(111, "Ananya", "R", Gender.FEMALE, 26, 2026, 65000));
        list.add(new EmployeeDTO(112, "Rahul", "K", Gender.MALE, 28, 2026, 75000));
        list.add(new EmployeeDTO(113, "Divya", "S", Gender.FEMALE, 29, 2026, 85000));
        list.add(new EmployeeDTO(114, "Manoj", "P", Gender.MALE, 32, 2026, 90000));
        list.add(new EmployeeDTO(115, "Pooja", "M", Gender.FEMALE, 24, 2026, 42000));
        list.add(new EmployeeDTO(116, "Kiran", "B", Gender.MALE, 27, 2020, 55000));
        list.add(new EmployeeDTO(117, "Aishwarya", "N", Gender.FEMALE, 35, 2026, 95000));
        list.add(new EmployeeDTO(118, "Arjun", "D", Gender.MALE, 30, 2022, 80000));
        list.add(new EmployeeDTO(119, "Lakshmi", "G", Gender.FEMALE, 42, 2012, 70000));
        list.add(new EmployeeDTO(120, "Vikram", "S", Gender.MALE, 38, 2026, 110000));



        //fetch names based on female

        list.stream().filter(employeeDTO -> employeeDTO.getGender()==Gender.FEMALE).
                forEach(employee -> System.out.println(employee));

        System.out.println("Employees whose salary is greater than 50000:");
        list.stream().filter(employeeDTO -> employeeDTO.getSalary()>50000).
                forEach(employeeDTO -> System.out.println(employeeDTO));


        System.out.println("Female employees with salary greater than 50000:");


        list.stream().filter(employeeDTO -> employeeDTO.getGender()==Gender.FEMALE&& employeeDTO.getSalary()>50000).
                forEach(employeeDTO -> System.out.println(employeeDTO));

        System.out.println("whose age between 25 to 35");

        list.stream().filter(employeeDTO -> employeeDTO.getAge()>=25 && employeeDTO.getAge()<=35).
                forEach(employeeDTO -> System.out.println(employeeDTO));


        System.out.println("Fetch employees who joined before 2026");

        list.stream().filter(employeeDTO -> employeeDTO.getJoiningYear()<2026).
                forEach(employeeDTO -> System.out.println(employeeDTO));


        //Fetch employees whose salary is between ₹40,000 and ₹80,000
        System.out.println("Fetch employees whose salary is between ₹40,000 and ₹80,000");

        list.stream().filter(employeeDTO -> employeeDTO.getSalary()>=40000 &&employeeDTO.getSalary()<=80000).
                forEach(employeeDTO -> System.out.println(employeeDTO));


        System.out.println("get employees age only");

        list.stream().map(employeeDTO -> employeeDTO.getAge()).
                forEach(age-> System.out.println(age));


        System.out.println("employees names with uppercase");

        list.stream().map(employeeDTO -> employeeDTO.getFirstName().toUpperCase()).
                forEach(names-> System.out.println(names));


        System.out.println("Female Employees names");

        list.stream().filter(employeeDTO -> employeeDTO.getGender() == Gender.FEMALE).
                map(femaleEmployee -> femaleEmployee.getFirstName() ).
                forEach(firstName-> System.out.println(firstName));



        System.out.println("Employees earning more than 50000 with uppercase names");

        list.stream().filter(employeeDTO -> employeeDTO.getSalary()>50000).
                map(employee -> employee.getFirstName().toUpperCase()).forEach(names-> System.out.println(names));

    }

}
