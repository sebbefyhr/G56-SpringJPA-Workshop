package com.fyr.lexiconspringjpaworkshop.repository;

import com.fyr.lexiconspringjpaworkshop.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Optional;


@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {

    //TODO -- TEST this repo.
    //TODO -- make sure meets requirements.

    Optional<Book> findByIsbnIgnoreCase(String isbn);
    Collection<Book> findAllByTitleContaining(String title);
    Collection<Book> findAllByMaxLoanDaysIsLessThan(int maxLoanDaysIsLessThan);


}
