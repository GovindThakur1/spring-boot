package com.govind.jpa.repositories;

import com.govind.jpa.models.Author;
import jakarta.persistence.NamedQuery;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author, Integer> , JpaSpecificationExecutor<Author> {

    // derived query methods

    // "select * from Author where first_name = '?' "
    List<Author> findAllByFirstName(String fn);


    // ignoring the case of first_name
    List<Author> findAllByFirstNameIgnoreCase(String fn);


    // First name containing any text
    // select * from author where first_name like '%ovi%' // like in govind
    List<Author> findAllByFirstNameContainingIgnoreCase(String firstName);


    // First name starting with a given string value
    // select * from author where first_name like 'al%'
    List<Author> findAllByFirstNameStartsWithIgnoreCase(String firstName);


    // First name ending with a given string value
    // select * from author where first_name like 'al%'
    List<Author> findAllByFirstNameEndingWithIgnoreCase(String firstName);


    // Filtering using some particular names
    // select * from author where first_name in ('ram', 'shyam', 'gopal')
    List<Author> findAllByFirstNameInIgnoreCase(List<String> firstNames);



    // ---------------- Custom Queries ------------------


    // update author s set a.age = 22 where a.id = 1
    @Modifying
    @Transactional
    @Query("update Author a set a.age = :age where a.id = :id")
    int updateAuthor(int age, int id);


    @Modifying
    @Transactional
    @Query("update Author a set a.age = :age")
    void updateAllAuthorsAges(int age);


    // named queries
    // Named query. -> @NamedQuery
    List<Author> findByNamedQuery(@Param("age") int age);

    @Modifying
    @Transactional
    void updateAllByNamedQuery(@Param("age") int age);



}
