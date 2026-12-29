package com.xworkz.info.dto;

import com.xworkz.info.gender.Gender;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class EmployeeDTO {

    private int employeeId;
    private String firstName;
    private  String lastName;
    private Gender gender;
    private int age;
    private  int joiningYear;
    private double salary;
}
