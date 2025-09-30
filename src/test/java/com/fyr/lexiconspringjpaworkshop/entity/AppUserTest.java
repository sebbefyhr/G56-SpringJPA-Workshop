package com.fyr.lexiconspringjpaworkshop.entity;


import com.fyr.lexiconspringjpaworkshop.repository.AppUserRepository;
import com.fyr.lexiconspringjpaworkshop.repository.DetailsRepository;
import lombok.val;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;


@DataJpaTest
public class AppUserTest {

    @Autowired
    private AppUserRepository appUserRepository;
    @Autowired
    private DetailsRepository detailsRepository;


    private AppUser a1;
    private AppUser a2;
    private AppUser a3;
    private AppUser a4;

    @BeforeEach
    void initData() {

        a1 = new AppUser("username", "password", LocalDate.now(),
                new Details("usersname@Lexicon.com", "seb fyr", LocalDate.parse("1990-09-26")), new ArrayList<>());

        a2 = new AppUser("S.El", "RootAdmin", LocalDate.of(2022, 05, 22),
                new Details("seimon@lexicon.com", "simon el", LocalDate.parse("1985-05-05")), new ArrayList<>());

        a3 = new AppUser("Mackan", "123456", LocalDate.of(1900, 12, 24),
                new Details("Markus@Leixon.se", "Markus gudmundsen", LocalDate.parse("1980-11-13")), new ArrayList<>());

        a4 = new AppUser("MerriPerri", "qwerty", LocalDate.of(2024, 10, 10),
                new Details("mehrdad@Spray.se", "Mehdrdad J", LocalDate.parse("2000-01-03")), new ArrayList<>());

        appUserRepository.saveAll(List.of(a1, a2, a3, a4));
    }

    @Test
    void findAppUserTest() {

        List<AppUser> list = (List<AppUser>) appUserRepository.findAll();
        assertEquals(list.size(), 4);

        AppUser au1 = appUserRepository.findById(1).get();
        assertNotNull(au1);
        assertTrue(au1.getUsername() == "username");

        AppUser byUserName = appUserRepository.findByUsernameIgnoreCase("mERRIpERRI").get();
        assertNotNull(byUserName);
        assertTrue(byUserName.getRegDate().isEqual(LocalDate.of(2024, 10, 10)));

        List<AppUser> listOfRegDatesBetween =
                appUserRepository.findByRegDateAfterAndRegDateBefore(LocalDate.of(1000, 01, 01), LocalDate.of(2022, 05, 20));
        assertEquals(listOfRegDatesBetween.size(), 1);

        List<AppUser> listByDetailsID = appUserRepository.findByUserDetailsId(3);

        assertFalse(listByDetailsID.size() == 2);

        listByDetailsID = appUserRepository.findByUserDetailsId(1);
        assertEquals(listByDetailsID.size(), 1);


        Optional<AppUser> findByDetsEmail = appUserRepository.findByUserDetailsEmailIgnoreCase("usersname@Lexicon.com");

        System.out.println(findByDetsEmail.get());

    }

    @Test
    void updateAppUserTest() {
        AppUser au = appUserRepository.findById(1).get();
        String oldPass = au.getPassword();

        au.setUsername("username_Admin");
        au.setPassword("ADMIN!!!VIP");
        au = appUserRepository.save(au);

        assertFalse(au.getPassword() == oldPass);

        assertTrue(au.getRegDate().isEqual(LocalDate.now()));
    }

    @Test
    void DeleteAppUserTest() {

        List<AppUser> list = (List<AppUser>) appUserRepository.findAll();
        assertTrue(list.size() == 4);

        appUserRepository.deleteById(4);
        list = (List<AppUser>) appUserRepository.findAll();
        assertEquals(list.size(), 3);

        appUserRepository.delete(a1);
        list = (List<AppUser>) appUserRepository.findAll();
        assertEquals(list.size(), 2);
        assertTrue(list.contains(a2));

    }
}
