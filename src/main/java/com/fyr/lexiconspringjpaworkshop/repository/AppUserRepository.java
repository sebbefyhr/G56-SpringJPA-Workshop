package com.fyr.lexiconspringjpaworkshop.repository;

import com.fyr.lexiconspringjpaworkshop.entity.AppUser;
import org.springframework.cglib.core.Local;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


@Repository
public interface AppUserRepository extends CrudRepository<AppUser, Integer> {


    //TODO -- Ask simon if ignorecase is ok in this instance?
    Optional<AppUser> findByUsernameIgnoreCase(String username);
    List<AppUser> findByRegDateAfterAndRegDateBefore(LocalDate afterDate, LocalDate beforeDate);
    List<AppUser> findByUserDetailsId(int id);
    Optional<AppUser> findByUserDetailsEmailIgnoreCase(String email);

}
