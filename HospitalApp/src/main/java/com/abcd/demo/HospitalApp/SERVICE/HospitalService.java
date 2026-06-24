package com.abcd.demo.HospitalApp.SERVICE;

import java.util.List;
import com.abcd.demo.HospitalApp.DTO.HospitalDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abcd.demo.HospitalApp.ENTITY.HospitalEntity;
import com.abcd.demo.HospitalApp.REPOSITORY.HospitalRepository;

@Service
public class HospitalService {

	@Autowired
    HospitalRepository hospitalRepository;
	
	public String createHospital(HospitalEntity hospital)
    {
		hospitalRepository.save(hospital);
        return "Hospital record created successfully!";
    }
	
	public List<HospitalEntity> readAllHospitals()
    {
        return hospitalRepository.findAll();
    }
	
	public HospitalDTO readParticularHospital(int id)
	{
        HospitalEntity HospitalInfo = hospitalRepository.findById(id).orElse(null);
        
        if (HospitalInfo == null) {
            return null;
        }
        
        HospitalDTO dto = new HospitalDTO();
        
        // MODIFIED: Synchronized camelCase setters to match standard DTO structures smoothly
        dto.setHospitalID(HospitalInfo.getHospitalId());
        dto.setHospitalName(HospitalInfo.getHospitalName());
        dto.setHospitalLocation(HospitalInfo.getHospitalLocation());
        
        return dto;
	}

	public void deleteParticularHospital(int id)
	{
		hospitalRepository.deleteById(id);
	}
}