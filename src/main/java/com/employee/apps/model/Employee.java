package com.employee.apps.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import org.springframework.boot.autoconfigure.web.WebProperties;

@Table(name = "employees")
@Entity
@Data
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Email is required")
    private String email;

    @Max(60)
    @Min(18)
    private int age;

    private  String department;
}
