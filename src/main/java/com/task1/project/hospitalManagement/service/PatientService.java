package com.task1.project.hospitalManagement.service;

import java.util.List;
import com.task1.project.hospitalManagement.dto.AddPatientRequestDto;
import com.task1.project.hospitalManagement.dto.PatientDto;

public interface PatientService {
    List<PatientDto> getAllPatients();

    PatientDto getPatientById(Long id);

    
    PatientDto createNewPatient(AddPatientRequestDto addPatientRequestDto);

    void deletePatientById(Long id);

    
   PatientDto updatePatient(Long id,AddPatientRequestDto addPatientRequestDto);

}
