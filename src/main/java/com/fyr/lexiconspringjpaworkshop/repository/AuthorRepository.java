package com.fyr.lexiconspringjpaworkshop.repository;

import com.fyr.lexiconspringjpaworkshop.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Optional;

@Repository
@EnableJpaRepositories
public interface AuthorRepository extends JpaRepository<Author, Integer> {

    Collection<Author> findByFirstName(String firstName);
    Collection<Author> findByLastName(String lastName);


    //TODO -- test to see if below queries are working?!.

    @NativeQuery("select '*' from author where first_name like '%str%' or last_name like '%str%'")
    Collection<Author> findByFirstNameContainingOrLastNameContaining(@Param("str") String str);


    @NativeQuery("update author set first_name = 'fname' and last_name = 'lname' where author_id = 'id'")
    Author updateNameById(@Param("fname")String fname, @Param("lname") String lname, @Param("id") int id);


    @NativeQuery("select '*' from author where author_id = (select '*' from books where author_id = 'id')")
    Collection<Author>findByWrittenBooksId(@Param("id")int id);


}

