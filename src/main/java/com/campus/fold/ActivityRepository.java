package com.campus.fold;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import jakarta.transaction.Transactional;

public interface ActivityRepository  extends CrudRepository<Activity, Integer>{
	@Query("from Activity A where A.category = :name ORDER BY A.id DESC")
	List<Activity> findAllBySociety(@Param("name") String name);
	List<Activity> findByCategory(String category);
	List<Activity> findByStatus(String status);
	List<Activity> findByNameContainingIgnoreCase(String keyword);
	@Modifying
	@Transactional
	@Query(value = "UPDATE activity SET status = 'Finished' WHERE date < CURDATE()", nativeQuery = true)
	int updateStatusToFinished();

	@Transactional
	default List<Activity> findAllWithUpdatedStatus() {
	    updateStatusToFinished();
	    return (List<Activity>) findAllByOrderByIdDesc();	
	    }
	List<Activity> findAllByOrderByIdDesc();
}

