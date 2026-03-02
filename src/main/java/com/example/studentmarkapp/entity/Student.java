package com.example.studentmarkapp.entity;


import jakarta.persistence.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "students")
public class Student implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "mark", nullable = false)
    private int mark;

    @Column(name = "grade", nullable = false)
    private String grade;

    @Column(name = "created_date")
    private LocalDateTime created_date;


    //Constructors
    public Student() {}

    public Student(Long id, String name, int mark, String grade, LocalDateTime created_date) {
        this.id = id;
        this.name = name;
        this.mark = mark;
        this.grade = grade;
        this.created_date = LocalDateTime.now();
    }

    //Getters and setters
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
    public long getMark() {
        return mark;
    }
    public void setMark(int mark) {
        this.mark = mark;
    }
    public String getGrade() {
        return grade;
    }
    public void setGrade(String grade) {
        this.grade = grade;
    }
    public LocalDateTime getCreated_date() {
        return created_date;
    }
    public void setCreated_date(LocalDateTime created_date) {
        this.created_date = created_date;
    }
}
