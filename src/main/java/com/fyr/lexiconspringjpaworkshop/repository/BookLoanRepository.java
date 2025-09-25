package com.fyr.lexiconspringjpaworkshop.repository;

import com.fyr.lexiconspringjpaworkshop.entity.Book;
import com.fyr.lexiconspringjpaworkshop.entity.BookLoan;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Optional;


@Repository
@EnableJpaRepositories
public interface BookLoanRepository extends JpaRepository<BookLoan, Integer> {

    //TODO -- TEST this repo.
    //TODO -- make sure meets requirements.

    Collection<BookLoan> findAllByBorrower_Id(int borrowerId);
    Collection<BookLoan> findAllByBook_Id(int bookId);
    Collection<BookLoan> findAllByReturnedIsFalse();

    //TODO - Rewrite this query to --> • Find all overdue book loans.
    Collection<BookLoan> findAllByDueDateIsBefore(LocalDate now);

    Collection<BookLoan> findAllByLoanDateIsAfterAndLoanDateBefore(LocalDate loanDateAfter, LocalDate loanDateBefore);

    @Modifying
    @Query(nativeQuery = true, value ="update book_loan bl set bl.returned = true where bl.id = :id")
    Optional<BookLoan> setIsReturnedIsTrue(@Param("id") int id);


    @Query("UPDATE BookLoan loan set loan.returned = true where loan.id = :id")
    void setIsReturnedTrue(@Param("id") int id);

}
