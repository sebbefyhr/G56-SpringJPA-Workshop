package com.fyr.lexiconspringjpaworkshop.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

public class DetailsTest {

    @Test
    void DetailsTest(){

        Details d1 = new Details("seimon@lexicon.com", "simon el", LocalDate.parse("1985-05-05"));
        Details d2 = new Details("Markus@Leixon.se", "Markus gudmundsen", LocalDate.parse("1980-11-13"));
        Details d3 = new Details("sebbe@outlook.com", "sebbe fyr", LocalDate.parse("1990-09-26"));
        Details d4 = new Details("mehrdad@Spray.se", "Mehdrdad J", LocalDate.parse("2000-01-03"));


        assertEquals(d2.getEmail(), "Markus@Leixon.se");

        assertTrue(d3.getBirthDate().isBefore(LocalDate.ofYearDay(2000, 01)));

    }
}
