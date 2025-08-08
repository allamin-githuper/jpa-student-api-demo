package com.agietsoft.demo.student;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.Period;

// @Entity Map class to our database
// @Table map our database table
@Entity
@Table
public class Student {
    @Id
    @SequenceGenerator(
            name = "student_sequence",
            sequenceName = "student_sequence",
            allocationSize = 1
    )

    // Add the default value
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "student_sequence"

    )
    private Long id;
    private String name;
    private String email;
    @Transient // no need for the age field to be created as a column in the database
    private int age;
    private LocalDate dob;

    // Constructor
    public Student() {
    }

    public Student(Long id, String name, String email, LocalDate dob) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.dob = dob;
    }

    // Here no id because the database will generate the id
    public Student(String name, String email, LocalDate dob) {
        this.name = name;
        this.email = email;
        this.dob = dob;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    public int getAge() {
        return Period.between(this.dob, LocalDate.now()).getYears();
    }

//    public void setAge(int age) {
//        this.age = age;
//    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    // Finally toString
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", age=" + this.getAge() +
                ", dob=" + dob +
                '}';
    }
}
