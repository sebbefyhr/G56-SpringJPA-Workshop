package com.fyr.lexiconspringjpaworkshop.entity;


import jakarta.persistence.*;
import lombok.*;


import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name="details")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Details {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", unique = true, updatable = false, nullable = false)
    private int id;

    @Setter
    @Column(name = "email", unique = true, length = 100, nullable = false)
    private String email;

    @Setter
    @Column(name = "name",nullable = false, length = 100)
    private String name;

    @Setter
    @Column(name = "birth_date",nullable = false )
    private LocalDate birthDate;

    public Details(String email, String name, LocalDate birthDate) {
        this.email = email;
        this.name = name;
        this.birthDate = birthDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Details details)) return false;
        return id == details.id && Objects.equals(email, details.email) && Objects.equals(name, details.name) && Objects.equals(birthDate, details.birthDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, email, name, birthDate);
    }
}
