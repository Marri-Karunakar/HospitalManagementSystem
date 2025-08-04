package com.hospitalspringbootrest.repository;






import java.util.List;




import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.hospitalspringbootrest.hospital.Hospital;
@Repository

public interface HospitalRepository extends JpaRepository<Hospital, Long>{
@Modifying
@Transactional
	Optional<List<Hospital>> findByLocation(String location);
@Modifying
@Transactional
Optional<List<Hospital>> findByRatingBetween(double minrating, double maxrating);
@Modifying
@Transactional
public Optional<List<Hospital>> findByLocationAndName(String location, String name);
@Modifying
@Transactional
@Query("SELECT h FROM Hospital h WHERE h.location = :location AND h.rating BETWEEN :minrating AND :maxrating")
public List<Hospital> findByLocationAndRatingBetween(String location, double minrating, double maxrating);
@Transactional
@Modifying
List<Hospital> findByRatingGreaterThanOrderByRatingAsc(double rating);
@Transactional
@Modifying
void deleteByEmail(String email);
@Transactional
@Modifying
boolean existsByEmail(String email);
@Modifying
@Transactional
boolean existsByRatingBetween(double minrating, double maxrating);
@Modifying
@Transactional
void deleteByRatingBetween(double minrating, double maxrating);

}

