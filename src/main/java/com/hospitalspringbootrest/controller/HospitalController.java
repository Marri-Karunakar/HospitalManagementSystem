package com.hospitalspringbootrest.controller;



import java.time.LocalDateTime;



import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalspringbootrest.apiresponse.ApiResponse;
import com.hospitalspringbootrest.hospital.Hospital;
import com.hospitalspringbootrest.service.HospitalService;

@RestController
@RequestMapping("api/v1")
public class HospitalController {
@Autowired
HospitalService hospitalService;
@PostMapping("/savehospital")
public ResponseEntity<Hospital> saveHospital(@RequestBody Hospital hospital){
			Hospital savedHospital=hospitalService.saveHospital(hospital);
	return ResponseEntity.status(HttpStatus.CREATED)
			.header("info","data successfully saved")
			.body(savedHospital);
	
}

@PostMapping("/saveallhospitals")
public ResponseEntity<List<Hospital>> saveAllHospital(@RequestBody List<Hospital> hospitals){
	List<Hospital> hospitalss=hospitalService.saveAllHospital(hospitals);
	return ResponseEntity.status(HttpStatus.CREATED)
			.header("info","employs saved successfully")
			.body(hospitalss);
}


@GetMapping("/getallhospitals")
public ResponseEntity<List<Hospital>> getAllHospitals() {
    ResponseEntity<List<Hospital>> hospitals = hospitalService.getAllHospitals();
    return ResponseEntity.status(HttpStatus.OK)
                         .header("information", "getting employees successfully")
                         .body(hospitals.getBody());
}

@GetMapping("/gethospitalById/{id}")
public ResponseEntity<?> getHospitalById(@PathVariable ("id") Long id) {
Optional<Hospital> hospital=hospitalService.getHospitalById(id);
	if(hospital.isPresent()) {
    return ResponseEntity.status(HttpStatus.OK)
    		.header("information", "employee by id successfully done")
    		.body(hospital.get());
	}
	else {
		ApiResponse apiResponse=new ApiResponse();
		apiResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
		apiResponse.setErrorMessages("employee not found by id");
		apiResponse.setTimeStamp(LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.header("information","Employee not found")
				.body(apiResponse);
	}
	
}
@GetMapping("/gethospitalBylocation/{location}")
public ResponseEntity<?> getHospitalByLocation(@PathVariable ("location") String location) {
Optional<List<Hospital>> hospital=hospitalService.getHospitalByLocation(location);
	if(hospital.isPresent()) {
    return ResponseEntity.status(HttpStatus.OK)
    		.header("information", "employee by id successfully done")
    		.body(hospital.get());
	}
	else {
		ApiResponse apiResponse=new ApiResponse();
		apiResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
		apiResponse.setErrorMessages("employee not found by location"+location);
		apiResponse.setTimeStamp(LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.header("information","Employee not found")
				.body(apiResponse);
	}
	
}

@GetMapping("/rating/{minrating}/{maxrating}")
public ResponseEntity<?> getByRating(@PathVariable ("minrating") double minrating,@PathVariable ("maxrating") double maxrating){
	Optional <List<Hospital>> hospital=hospitalService.getHospitalByRating(minrating,maxrating);
	if(hospital.isPresent()) {
		return ResponseEntity.status(HttpStatus.OK)
	    		.header("information", "employee by salary successfully retrived")
	    		.body(hospital.get());
	}
	else {
		ApiResponse apiResponse=new ApiResponse();
		apiResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
		apiResponse.setErrorMessages("employee not found by id");
		apiResponse.setTimeStamp(LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.header("information","hospital not found")
				.body(apiResponse);
	}
}

@GetMapping("/getbylocationandname/{location}/{name}")
public ResponseEntity<?> getByLocationAndName(@PathVariable ("location") String location,@PathVariable ("name") String name){
	Optional<List<Hospital>> locAndName=hospitalService.getHospitalByLocationAndName(location,name);
	if(locAndName.isPresent()) {
	return ResponseEntity.status(HttpStatus.CREATED)
			.header(location,name)
			.body(locAndName);
	}
	else {
		ApiResponse apiResponse=new ApiResponse();
		apiResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
		apiResponse.setErrorMessages("hospital not found by location"+location);
		apiResponse.setTimeStamp(LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.header("information","hospital not found")
				.body(apiResponse);
	}
}
@GetMapping("/getbylocationandrating/{location}/{minrating}/{maxrating}")
public ResponseEntity<List<Hospital>> getByLocationAndRating(@PathVariable ("location") String location,@PathVariable ("minrating") double minrating,@PathVariable ("maxrating") double maxrating){
	List<Hospital> locAndRating=hospitalService.getHospitalByLocationAndRatingBetween(location,minrating,maxrating);
	return ResponseEntity.status(HttpStatus.CREATED)
			.header("info","hospitals retrived successfully")
			.body(locAndRating);
	}
@GetMapping("/getbysortbyrating/{rating}")
public ResponseEntity<List<Hospital>> getSortByRating(@PathVariable ("rating") double rating){
	List<Hospital> sortedhospitals=hospitalService.getHospitalsSortByRating(rating);
	return ResponseEntity.status(HttpStatus.CREATED)
			.header("info","data retrived by sorted order of rating")
			.body(sortedhospitals);
	}
//	else {
//		ApiResponse apiResponse=new ApiResponse();
//		apiResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
//		apiResponse.setErrorMessages("hospital not found by rating");
//		apiResponse.setTimeStamp(LocalDateTime.now());
//		
//		return ResponseEntity.status(HttpStatus.NOT_FOUND)
//				.header("information","hospital not found")
//				.body(apiResponse);
//	}
//}

@DeleteMapping("/deletebyid/{id}")
public ResponseEntity<Hospital> deleteById(@PathVariable ("id") Long id){
	hospitalService.deleteById(id);
	return ResponseEntity.status(HttpStatus.NO_CONTENT)
			.header("info","hospital deleted successfully")
			.build();
}

@DeleteMapping("/delete-by-email/{email}")
public ResponseEntity<ApiResponse> deleteByEmail(@PathVariable("email") String email){
	boolean status =hospitalService.deleteByEmail(email);
	if(status) {
		return ResponseEntity.status(HttpStatus.NO_CONTENT)
				.header("info","employ with"+email+"is deleted")
				.build();
	}
	else {
		ApiResponse apiResponse=new ApiResponse();
		apiResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
		apiResponse.setErrorMessages("employee with"+email+"not found");
		apiResponse.setTimeStamp(LocalDateTime.now());
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.header("info","data is not founded")
				.body(apiResponse);
			}
}
@DeleteMapping("/deletebyratingbetween/{startrating}/{endrating}")
public ResponseEntity<?> deleteByRatingBetween(@PathVariable("startrating") double startrating,
                                               @PathVariable("endrating") double endrating) {
    hospitalService.deleteByRatingBetween(startrating, endrating);

    return ResponseEntity.status(HttpStatus.NO_CONTENT)
            .header("info", "Data deleted")
            .build();
}

}