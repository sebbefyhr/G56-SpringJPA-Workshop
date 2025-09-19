package com.fyr.lexiconspringjpaworkshop.repository;

import com.fyr.lexiconspringjpaworkshop.entity.Details;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DetailsRepository extends CrudRepository<Details, Integer> {

    //TODO -- Ask simon if ignorecase is ok in this instance?
    Optional<Details> findByEmailIgnoreCase(String email);

    //TODO -- Ask simon if ignorecase is ok in this instance?
    List<Details> findByNameContainingIgnoreCase(String s);

    List<Details> findByNameIgnoreCase(String name);

}
