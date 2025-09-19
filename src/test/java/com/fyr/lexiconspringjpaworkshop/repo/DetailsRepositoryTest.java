package com.fyr.lexiconspringjpaworkshop.repo;


import com.fyr.lexiconspringjpaworkshop.entity.Details;
import com.fyr.lexiconspringjpaworkshop.repository.DetailsRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class DetailsRepositoryTest {

    @Autowired
    private DetailsRepository detailsRepository;

    private Details d1;
    private Details d2;
    private Details d3;
    private Details d4;

    @BeforeEach
    void initData(){
        d1 = new Details("seimon@lexicon.com", "simon el", LocalDate.parse("1985-05-05"));
        d2 = new Details("Markus@Leixon.se", "Markus gudmundsen", LocalDate.parse("1980-11-13"));
        d3 = new Details("sebbe@outlook.com", "sebbe fyr", LocalDate.parse("1990-09-26"));
        d4 = new Details("mehrdad@Spray.se", "Mehdrdad J", LocalDate.parse("2000-01-03"));

        detailsRepository.save(d1);
        detailsRepository.save(d2);
        detailsRepository.save(d3);
        detailsRepository.save(d4);
    }


    @Test
    void findDetails(){

        List<Details> list = (List<Details>) detailsRepository.findAll();

        assertEquals(list.size(), 4);

        List<Details> list2 = detailsRepository.findByNameContainingIgnoreCase("se");
        assertEquals(list2.size(), 2);

        Details d = detailsRepository.findByEmailIgnoreCase("mehrdad@Spray.se").get();
        assertNotNull(d);

        List<Details> list3 = detailsRepository.findByNameContainingIgnoreCase("sebbe");
        assertFalse(list.isEmpty());
    }

    @Test
    void updateTest(){

        Details d7 = detailsRepository.findById(3).get();
        d7.setName("coolio");
        detailsRepository.save(d7);

        Details d9 = detailsRepository.findById(3).get();

        assertTrue(d9.getName() == "coolio");

        Details det = detailsRepository.findById(1).get();
        det.setBirthDate(LocalDate.of(1001, 06, 30));

        detailsRepository.save(det);

        Details det2 = detailsRepository.findById(1).get();

        assertTrue(det2.getBirthDate().isBefore(LocalDate.ofYearDay(1500, 02)));

    }

    @Test
    void deleteTest(){

        detailsRepository.deleteById(5);

        detailsRepository.delete(d3);
        List<Details> list2 = (List<Details>) detailsRepository.findAll();


        assertEquals(list2.size(), 2);


        assertFalse(list2.contains(d3));

        detailsRepository.delete(d1);
        List<Details> list = (List<Details>) detailsRepository.findAll();


        assertFalse(list.contains(d1));
    }


}
