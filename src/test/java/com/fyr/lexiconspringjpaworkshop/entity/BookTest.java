package com.fyr.lexiconspringjpaworkshop.entity;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.*;


@DataJpaTest
class BookTest {

    @Test
    void BookTest(){

        Book b = new Book();

        b.setId(3);
        b.getId();
    }

}