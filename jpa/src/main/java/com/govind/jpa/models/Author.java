package com.govind.jpa.models;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
//@Builder
@SuperBuilder // to access the parent class fields, use @SuperBuilder


@NamedQueries(
        {
                @NamedQuery(
                        name = "Author.findByNamedQuery",
                        query = "select a from Author a where a.age >= :age"
                ),

                @NamedQuery(
                        name = "Author.updateAllByNamedQuery",
                        query = "update Author a set a.age = :age"
                )
        }
)

public class Author extends BaseEntity {

    private String firstName;
    private String lastName;

    @Column(
            unique = true,
            nullable = false
    )
    private String email;
    private int age;


    @ManyToMany(mappedBy = "authors", fetch = FetchType.EAGER)
    private List<Course> courses;


}
