package com.fyr.lexiconspringjpaworkshop.entity;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "app_user")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter
    @Column(name = "id", nullable = false, updatable = false, unique = true)
    private int id;

    @Setter
    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Setter
    @Column(nullable = false, length = 40)
    @ToString.Exclude
    private String password;

    @Column(name = "reg_date")
    private LocalDate regDate;

    @Setter
    @OneToOne
    @JoinColumn(name = "details_id")
    @Cascade(CascadeType.ALL)
    private Details userDetails;

    @Setter
    @OneToMany
    @JoinColumn(name = "bookloan_id")
    @Cascade(CascadeType.ALL)
    private List<BookLoan> bookLoans;

    public AppUser(String username, String password, LocalDate regDate, Details userDetails, List<BookLoan> bookLoans) {
        this.username = username;
        this.password = password;
        this.regDate = regDate;
        this.userDetails = userDetails;
        this.bookLoans = bookLoans;
    }

    public void addBookLoan(BookLoan bl) {

        if (!bl.getBook().isAvailable()) {
            throw new RuntimeException("Book is not available, choose another book");
        }
        //TODO -- ask simon if correct way? if bi-directional this way.

        if (bl == null) return;

        if (!bookLoans.contains(bl)) {
            bookLoans.add(bl);
        }
        bl.setBorrower(this);
        bl.getBook().setAvailable(false);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AppUser appUser)) return false;
        return id == appUser.id && Objects.equals(username, appUser.username) && Objects.equals(password, appUser.password) && Objects.equals(regDate, appUser.regDate) && Objects.equals(userDetails, appUser.userDetails);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, username, password, regDate, userDetails);
    }
}
