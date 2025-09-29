package com.fyr.lexiconspringjpaworkshop.entity;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;


@DataJpaTest
class BookTest {

    @Test
    void BookTest() {

        Book a = new Book(1, "294820234-234-542", "CHildren of the corn", 5, new HashSet<>());
        Book b = new Book(2, "-123-34512-675-se", "harry potter", 10, new HashSet<>());

        HashSet<Author> set = new HashSet<>();
        set.add(new Author("J.K", "rowling", new HashSet<>()));
        set.add(new Author("stephen", "King", new HashSet<>()));
        a.setAuthors(set);
        b.setAuthors(set);
        b.setId(3);
        b.getId();

        assertTrue(!a.getAuthors().isEmpty());
        assertEquals(b.getAuthors().size(), 2);

        assertEquals(a.getId(), 1);
        assertTrue(b.getTitle().contains("harry"));

        assertTrue(b != a);
    }

}