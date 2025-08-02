package com.govind.springdatajpa.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    @Column(name = "fname", length = 40)
    private String firstName;
    @Column(name = "lname")
    private String lastName;
    @Column(unique = true)
    private String email;
    private int age;


    // if we dont want any field to be updatable any time such as creation date,
//    @Column(updatable = false, insertable = false)
//    private String someColumn;

    @OneToOne(
            mappedBy = "student",
            cascade = CascadeType.ALL
    )
    private StudentProfile studentProfile;

    @ManyToOne
    @JoinColumn(name = "school_id")
    @JsonBackReference // means do not serialise the child i.e. school object
    private School school;


    public Student(String firstName, String lastName, String email, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.age = age;
    }
}
