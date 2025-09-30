package com.fyr.lexiconspringjpaworkshop.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Objects;

@Entity
@Getter
@Setter
@ToString
@Table(name="book_loan")
public class BookLoan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "bookloan_id", unique = true, nullable = false, updatable = false)
    private int id;

    @Column(name="loan_date", nullable = false, updatable = false)
    private LocalDate loanDate;

    @Column(name="due_date", nullable = false)
    private LocalDate dueDate;

    @Column(name="returned", nullable = false)
    private boolean returned;

    @ManyToOne(fetch = FetchType.LAZY,
                    cascade = CascadeType.DETACH)
    @JoinColumn(name="app_user_id")
    private AppUser borrower;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.DETACH)
    @JoinColumn(name="book_id")
    private Book book;

    //TODO -- Go through the cascadetypes to make sure they are correct.

    public BookLoan(){}

    public BookLoan(LocalDate loanDate, LocalDate dueDate, boolean returned, AppUser borrower, Book book) {
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.returned = returned;
        this.borrower = borrower;
        this.book = book;
    }
    public BookLoan(LocalDate loanDate, boolean returned, AppUser borrower, Book book) {
        this.loanDate = loanDate;
        this.dueDate = calculateDueDate(loanDate, book.getMaxLoanDays());
        this.returned = returned;
        this.borrower = borrower;
        this.book = book;
    }


    public BookLoan(int id, LocalDate loanDate, LocalDate dueDate, boolean returned, AppUser borrower, Book book) {
        this.id = id;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.returned = returned;
        this.borrower = borrower;
        this.book = book;
    }

    private LocalDate calculateDueDate(LocalDate loanDate, int maxLoanDays) {
        return loanDate.plusDays(maxLoanDays);

    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof BookLoan bookLoan)) return false;
        return id == bookLoan.id && returned == bookLoan.returned && Objects.equals(loanDate, bookLoan.loanDate) && Objects.equals(dueDate, bookLoan.dueDate) && Objects.equals(borrower, bookLoan.borrower) && Objects.equals(book, bookLoan.book);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, loanDate, dueDate, returned, borrower, book);
    }
}
