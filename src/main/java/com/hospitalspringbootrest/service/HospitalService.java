package com.hospitalspringbootrest.service;

import java.util.List;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.hospitalspringbootrest.hospital.Hospital;
import com.hospitalspringbootrest.repository.HospitalRepository;

@Service
public class HospitalService {
@Autowired
HospitalRepository hospitalRepository;

public Hospital saveHospital(Hospital hospital) {

	return hospitalRepository.save(hospital);
}

public ResponseEntity<List<Hospital>> getAllHospitals() {
	 List<Hospital> savedhospitals=hospitalRepository.findAll();
	 return ResponseEntity.ok(savedhospitals);
}

public Optional<Hospital> getHospitalById(Long id) {
	// TODO Auto-generated method stub
	
	return hospitalRepository.findById(id);
}

public Optional<List<Hospital>> getHospitalByLocation(String location) {
    return hospitalRepository.findByLocation(location);
}

public List<Hospital> saveAllHospital(List<Hospital> hospitals) {
	 return hospitalRepository.saveAll(hospitals);
}

public Optional<List<Hospital>> getHospitalByRating(double minrating, double maxrating) {
Optional<List<Hospital>> hospital=hospitalRepository.findByRatingBetween(minrating,maxrating);
	return hospital;
}

public Optional<List<Hospital>> getHospitalByLocationAndName(String location, String name) {
	Optional<List<Hospital>> hospiOptional=	hospitalRepository.findByLocationAndName(location,name);
	return hospiOptional;
}

public List<Hospital> getHospitalByLocationAndRatingBetween(String location, double minrating,
		double maxrating) {
List<Hospital>	locandrating=hospitalRepository.findByLocationAndRatingBetween(location,minrating,maxrating);
return locandrating;
}

public List<Hospital> getHospitalsSortByRating(double rating) {
	// TODO Auto-generated method stub
	return hospitalRepository.findByRatingGreaterThanOrderByRatingAsc(rating);
}

public void deleteById(Long id) {
	// TODO Auto-generated method stub
}

public boolean deleteByEmail(String email) {
	if(hospitalRepository.existsByEmail(email)) {
		hospitalRepository.deleteByEmail(email);
		return true;
		
	}
	return false;
}
public void deleteByRatingBetween(double startrating, double endrating) {
    
    hospitalRepository.deleteByRatingBetween(startrating, endrating);
}




}
