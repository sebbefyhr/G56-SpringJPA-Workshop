package com.fyr.lexiconspringjpaworkshop.repository;

import com.fyr.lexiconspringjpaworkshop.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Integer> {

    Collection<Author> findByFirstName(String firstName);
    Collection<Author> findByLastName(String lastName);


    //TODO -- test to see if below queries are working?!.

    @Query("select '*'a from author where a.first_name like %?1% or  a.last_name like %?1%")
    Collection<Author> findByFirstNameContainingOrLastNameContaining(@Param("str") String str);

    @Query("update author a set a.first_name = ?1, a.last_name = ?2 where a.id = ?3")
    Author updateNameById(String fname, String lname, int id);


    @Query("select '*'a from author where a.id = (select '*' b from book where b.id = ?1 )")
    Collection<Author>findByWrittenBooksId(@Param("id")int id);


}

