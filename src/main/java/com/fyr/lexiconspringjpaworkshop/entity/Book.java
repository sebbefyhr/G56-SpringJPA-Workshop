package com.fyr.lexiconspringjpaworkshop.entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.Objects;
import java.util.Set;

@Entity
@Table(name="books")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="book_id", unique = true, updatable  = false, nullable = false)
    private int id;

    @Column(name="isbn")
    private String isbn;

    @Column(name="title")
    private String title;

    @Column(name="max_loan_days")
    private int maxLoanDays;

    @ManyToMany(mappedBy = "writtenBooks")
    private Set<Author> authors;

    //TODO -- go over this class to make sure it is as should be.

    public Book(String isbn, String title, int maxLoanDays) {
        this.isbn = isbn;
        this.title = title;
        this.maxLoanDays = maxLoanDays;
    }
    public Book(String isbn, String title, int maxLoanDays, Set<Author> authors) {
        this.isbn = isbn;
        this.title = title;
        this.maxLoanDays = maxLoanDays;
        this.authors = authors;
    }

    public void addAuthor( Author author){

        //TODO -- test to see it works correct.

        if(author == null) return;

        if(!author.getWrittenBooks().contains(this)) {
            author.getWrittenBooks().add(this);
        }
        if(!authors.contains(author)){
            authors.add(author);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Book book)) return false;
        return id == book.id && maxLoanDays == book.maxLoanDays && Objects.equals(isbn, book.isbn) && Objects.equals(title, book.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, isbn, title, maxLoanDays);
    }
}
