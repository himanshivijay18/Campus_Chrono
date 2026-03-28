package com.campus.fold;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface SocietyRepository extends CrudRepository<Society, Integer> {

    @Query("SELECT s FROM Society s WHERE s.name = :name AND s.password = :password")
    Society findByNameAndPassword(String name, String password);
    Society findByName(String name);
    long count();
	List<Society> findByNameContainingIgnoreCase(String keyword);
}
