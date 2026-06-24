package com.abcd.demo.HospitalApp.CONTROLLER;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abcd.demo.HospitalApp.DTO.HospitalDTO;
import com.abcd.demo.HospitalApp.ENTITY.HospitalEntity;
import com.abcd.demo.HospitalApp.SERVICE.HospitalService;

@RestController
@RequestMapping("/hospitals") // Note: If your DoctorService calls "/hospital/id/", change this to "/hospital"
public class HospitalController {
	
	@Autowired
	HospitalService hospitalService;
	
	@PostMapping("/create")
	public String recieveData(@RequestBody HospitalEntity hospitalDetails)
	{
		return hospitalService.createHospital(hospitalDetails);
	}
	
	@GetMapping("/all")
	public List<HospitalEntity> getAllHospitals() {
		return hospitalService.readAllHospitals();
	}
	
	// MODIFIED: Added missing endpoint to fetch a single hospital by ID
	@GetMapping("/id/{id}")
	public HospitalDTO getParticularHospital(@PathVariable int id) {
		return hospitalService.readParticularHospital(id);
	}
	
	@DeleteMapping("/{id}")
	public String deleteHospital(@PathVariable int id) {
		// MODIFIED: Fixed the method name to match your service implementation layer
		hospitalService.deleteParticularHospital(id);
		return "Hospital deleted successfully!";
	}

}